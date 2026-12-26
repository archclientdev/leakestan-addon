# De-obfuscation notes

## What the obfuscator did

Leakestan Addon V7 was protected with a string-pool / invokedynamic obfuscator:

1. **Encrypted string constants.** Every string constant (and string array) in
   the bytecode was replaced with an `invokedynamic` instruction whose bootstrap
   method lived inside one of 46 dedicated machinery classes
   (`StringDecryptor001`-`StringDecryptor046` here). The pools were decrypted
   lazily at first class use.
2. **Opaque control-flow gates.** 105 call sites in business code call
   `O(int)` / `H(int)` — deterministic gate functions — before `lookupswitch`
   dispatch. `H(x)` = `8 * x`; `O` is a small permutation. They are driven by
   runtime-random anti-tamper checks that always cancel out, so the functions
   are pure and deterministic.
3. **Class-load handshake.** Constructors and static initializers contain a
   registration dance (`if (PoolBootstrap.check() != null)
   PoolBootstrap.register(new PoolBootstrap[n]);` style) wiring the global
   string-pool state.
4. **Junk members.** Every class carries a handful of `$seed`-style constant
   fields and vowel-free helper methods feeding the opaque predicates.

## Reconstruction pipeline

1. **JVM replay** of all 2,714 `invokedynamic` sites against the original jar
   recorded the decrypted value of every pool entry.
2. **Pass 1 (`LkUnobf`)** rewrote every obfuscated indy site in the bytecode:
   scalars became `ldc` literals, string arrays became per-class
   `stringPoolN` fields initialized by generated `initStringPoolN()` methods.
3. **Final pass (`LkFinal`)**:
   - cloned the two opaque gates `O`/`H` (with their baked-in pool state)
     into `leakestan.internal.ControlFlowGates`,
   - replaced the pool handshake with the documented stub
     `leakestan.internal.PoolBootstrap`,
   - deleted all 46 machinery classes,
   - renamed every business class to a semantic name (see CLASS-MAPPING.tsv),
   - renamed every junk field/method to a readable generated name
     (`opaqueSeed*`, `flowTable*`, `stringPool*`, `helper*`, ...),
   - rewrote `fabric.mod.json` and the mixin config.
4. **Constant folding (`LkFold`)**: folded the opaque-predicate constant
   arithmetic (`seed ^ ldc ^ seed`-style chains and always-true branches) into
   plain literals wherever the transformation could be proven safe. Every
   class was re-verified with a bytecode data-flow analyzer after folding;
   any class whose folded form did not verify perfectly was reverted to its
   unfolded (still correct) form.
5. **Verification** (all automated):
   - bytecode re-scan: zero references to any obfuscated name remain;
   - data-flow analysis of all 2,677 methods: no stack inconsistencies;
   - behavioral equivalence: `ControlFlowGates.O/H` produce bit-identical
     results to the original obfuscated gates over 300,000 inputs.
6. **Decompilation** with CFR 0.152 produced the source tree in this repo.

## Honesty notes

- `leakestan.internal.ControlFlowGates` and `leakestan.internal.PoolBootstrap`
  are the only obfuscator artifacts still present. They are documented,
  readable, and the former is proven behavior-identical; the latter only ever
  received `null` pools at its 16 call sites and its stub returns `null`
  accordingly.
- The opaque-predicate dispatch (`switch (ControlFlowGates.H(state))`) is kept
  as-is where it could not be proven constant — it reads as ordinary code and
  preserves the original control flow.
- Some generated members (`state*`, `helper*`, `stringPoolN`) carry generic
  names: their contents are opaque-predicate state that has no semantic
  meaning to preserve.
- The original obfuscated release and the pass-1 intermediate jar remain
  attached to the GitHub release for byte-level comparison.
