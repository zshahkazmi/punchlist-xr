package com.punchlistxr.domain

enum class Trade { GENERAL, PLUMBING, ELECTRICAL, PAINTING, CARPENTRY, TILING, HVAC }
enum class Severity(val points: Int) { COSMETIC(5), MINOR(15), MAJOR(40), SAFETY(100) }
enum class DefectStatus { OPEN, ASSIGNED, FIX_CLAIMED, VERIFIED_FIXED, REJECTED }

data class SpatialPin(val x: Float, val y: Float, val z: Float, val room: String)

data class Defect(
    val id: String,
    val title: String,
    val pin: SpatialPin,
    val severity: Severity,
    val trade: Trade,
    val status: DefectStatus = DefectStatus.OPEN,
    val assignee: String? = null,
    val photoBefore: String? = null,
    val photoAfter: String? = null,
    val createdAtEpochMs: Long,
    val fixedAtEpochMs: Long? = null
)
