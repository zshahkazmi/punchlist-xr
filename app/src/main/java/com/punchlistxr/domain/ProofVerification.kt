package com.punchlistxr.domain

/** A contractor saying "fixed" is a claim, not proof. Verified only with after-photo evidence. */
object ProofVerification {
    fun claimFix(d: Defect, photoAfter: String?, nowMs: Long): Defect =
        d.copy(status = DefectStatus.FIX_CLAIMED, photoAfter = photoAfter, fixedAtEpochMs = nowMs)

    fun verify(d: Defect): Defect = when {
        d.status != DefectStatus.FIX_CLAIMED -> d
        d.photoAfter.isNullOrBlank() -> d.copy(status = DefectStatus.REJECTED) // no proof, no pass
        else -> d.copy(status = DefectStatus.VERIFIED_FIXED)
    }
}
