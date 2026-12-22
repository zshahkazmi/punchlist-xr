package com.punchlistxr.domain

/** Counts always separate: claimed fixes are never merged into verified. */
data class PunchListSummary(
    val open: Int, val assigned: Int, val fixClaimed: Int,
    val verifiedFixed: Int, val rejected: Int, val riskScore: Int
) {
    companion object {
        fun of(defects: List<Defect>): PunchListSummary {
            fun count(s: DefectStatus) = defects.count { it.status == s }
            val risk = defects.filter { it.status != DefectStatus.VERIFIED_FIXED }
                .sumOf { it.severity.points }.coerceAtMost(100)
            return PunchListSummary(
                count(DefectStatus.OPEN), count(DefectStatus.ASSIGNED),
                count(DefectStatus.FIX_CLAIMED), count(DefectStatus.VERIFIED_FIXED),
                count(DefectStatus.REJECTED), risk
            )
        }
    }
}
