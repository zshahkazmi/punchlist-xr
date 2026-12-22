# PunchList XR

**Walk the house. Pin the defect. Prove the fix.**

A spatial punch-list (snagging) app for home builders, built for the PICO Space Program (Native Spatial SDK, Kotlin).

A builder or inspector walks a finished house in the headset and pins every defect where it actually is — cracked tile, paint drip, exposed wire. Each pin carries severity and trade. The contractor gets a list grouped by trade, fixes the item, and attaches an after-photo. **A claim of "fixed" without proof is rejected** — verified only with evidence. Counts (open / assigned / claimed / verified / rejected) always stay separate.

## Why spatial
A paper punch list says "bathroom, tile". A spatial pin *is* the location — the tiler walks straight to it, and the before/after proof is anchored to the same spot.

## Status
Domain logic built and unit-tested (defect pins, severity, trade assignment, proof verification, separate counts). Spatial scene integration is the emulator build step with an eligible teammate. Web companion demo in `demo/index.html` (seeded data, clearly labelled).

## Honest limits
Seeded demo data only; no real site data collected. Emulator/headset build not yet run.
