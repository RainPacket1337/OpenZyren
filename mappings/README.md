# Recovered symbol mappings

The tables originate from the supplied JVM archive and the recompiled source set. Original identifiers removed by obfuscation cannot be inferred exactly from a classfile. The current names are proposed semantic names or retained identifiers, with explicit status for each symbol.

| File | Entries | Meaning |
| --- | ---: | --- |
| classes.tsv | 476 | Original, normalized, previous and current JVM internal class name |
| methods.tsv | 4,038 | Original and current method name and JVM descriptor |
| fields.tsv | 1,970 | Original and current field name and JVM descriptor |
| locals.tsv | 7,665 | Decompiled local names, type-derived names and source scope |
| source-members.tsv | 13,939 | Source-level class, field, method and local inventory |

## Status values

- inferred_rename: proposed name based on source structure, signature, annotation, setting label or call sites. It is not a proven original identifier.
- existing_name: existing readable or compiler-standard name.
- unresolved_original_name: the original short identifier is retained pending further semantic analysis.
- compiler_generated_signature_match: candidate compiler-generated member matched by descriptor and access flags.
- inherited_signature_match: former bridge method is resolved via the superinterface in the reconstructed source.

All 476 original classes and 1,970 original field signatures have matching entries in the recompiled artifact. The 4,038 method mappings include 10 formerly declared bridge signatures now resolved via the parent Value interface. The build and smoke checks do not prove full behavioral equivalence.

The latest pass applies 358 additional class names. 1,222 original method entries and 600 original field entries have inferred semantic names; 19 method entries and 8 field entries match regenerated synthetic names. There are 1,894 methods and 1,209 fields whose original short names still need semantic recovery.
