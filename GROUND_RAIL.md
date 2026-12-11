# Ground Rail

A rail that looks exactly like a vanilla rail (it reuses the vanilla rail models and texture) and acts as electrical ground.

**Use:** place the Ground Rail like a normal rail, click it and place a connector on the clicked face
(connector, double, triple or quad connector). Every node of that connector is then connected to ground,
the same way a ground rod does it. Motors wired to such a connector use the rail as their return path.

**Recipe (Create):** Basin + Mechanical Mixer (no heat)
- 1x Copper Wire (`electroenergetics:copper_wire`)
- 64x Rail (`minecraft:rail`)
- -> 64x Ground Rail

Files: `content/ground_rail/*`, recipe in `src/main/resources/data/electroenergetics/recipe/mixing/ground_rail.json`.
