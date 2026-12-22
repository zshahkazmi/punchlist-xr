package com.punchlistxr.domain

object SampleData {
    val defects = listOf(
        Defect("d1", "Cracked tile by shower", SpatialPin(1.2f, 0.4f, -2.0f, "Bathroom"),
            Severity.MAJOR, Trade.TILING, createdAtEpochMs = 0),
        Defect("d2", "Paint drip on skirting", SpatialPin(-1.5f, 0.2f, -1.0f, "Living room"),
            Severity.COSMETIC, Trade.PAINTING, createdAtEpochMs = 0),
        Defect("d3", "Exposed wire near socket", SpatialPin(2.0f, 0.5f, -0.5f, "Kitchen"),
            Severity.SAFETY, Trade.ELECTRICAL, createdAtEpochMs = 0)
    )
}
