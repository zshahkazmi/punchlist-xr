package com.punchlistxr

import com.punchlistxr.domain.*
import org.junit.Assert.assertEquals
import org.junit.Test

class PunchListLogicTest {
    @Test fun claimWithoutProofIsRejected() {
        val d = SampleData.defects[0]
        val claimed = ProofVerification.claimFix(d, null, 1000)
        assertEquals(DefectStatus.REJECTED, ProofVerification.verify(claimed).status)
    }
    @Test fun claimWithProofVerifies() {
        val d = SampleData.defects[0]
        val claimed = ProofVerification.claimFix(d, "after.jpg", 1000)
        assertEquals(DefectStatus.VERIFIED_FIXED, ProofVerification.verify(claimed).status)
    }
    @Test fun countsStaySeparate() {
        val s = PunchListSummary.of(SampleData.defects)
        assertEquals(3, s.open); assertEquals(0, s.verifiedFixed)
    }
}
