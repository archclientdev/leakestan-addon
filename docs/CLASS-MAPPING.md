# Class name mapping (obfuscated -> de-obfuscated)

The original Leakestan Addon V7 release shipped with an obfuscator that renamed
every class, method and field to strings of `I`, `l`, `i`, `1` characters,
encrypted all string constants behind invokedynamic bootstrap methods, and
wrapped control flow in opaque predicates.

The full original-name mapping lives in [CLASS-MAPPING.tsv](CLASS-MAPPING.tsv)
(`old<TAB>new<TAB>reason`). Highlights:

| Original (obfuscated) | Reconstructed |
|---|---|
| `lilliIl.Iliili.IlIllll.IliIIlIill` | `leakestan.LeakestanAddon` |
| `lilliIl.Iliili.IlIllll.IIIIii.IIili` | `leakestan.mixin.ClientPlayNetworkHandlerMixin` |
| `lilliIl.Iliili.ElIllll.IIIIii.llIililI` | `leakestan.mixin.GameRendererMixin` |
| `lilliIl.Iliili.ElIllll.iIiii.*` (10 modules) | `leakestan.modules.*Module` |
| `lilliIl.Iliili.ElIllll.llllll.*` | `leakestan.chunk.*` |
| `lilliIl.Iliili.ElIllll.iliillIl.*` | `leakestan.world.*` |
| `lilliIl.Iliili.ElIllll.lIlIIIi.*` | `leakestan.render.*` |
| `lilliIl.Iliili.ElIllll.iIIllil.*` | `leakestan.gui.*` |
| 46 `StringDecryptorNNN` machinery classes | **deleted** (pools inlined as constants) |
| opaque-predicate gates `O(int)` / `H(int)` | `leakestan.internal.ControlFlowGates` (behavior-identical clone, verified over 300,000 inputs) |
| pool registration handshake | `leakestan.internal.PoolBootstrap` (stub) |
