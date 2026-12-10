package com.wangzan101.mika.core.run.record

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RunEventClipTest {
    @Test fun resultUnderCapIsKept() {
        val s = "x".repeat(RunEvent.MAX_FIELD * 5)
        assertEquals(s, RunEvent.clipResult(s))
    }

    @Test fun resultOverCapIsCutWithMarkerNamingOriginalLength() {
        val s = "x".repeat(RunEvent.MAX_RESULT + 10)
        val out = RunEvent.clipResult(s)
        assertTrue(out.startsWith("x".repeat(RunEvent.MAX_RESULT)))
        assertTrue(out, out.endsWith("…(已截短,原长 ${s.length} 字)"))
    }

    @Test fun plainFieldsStillClippedAtMaxField() {
        assertEquals(RunEvent.MAX_FIELD + "…(已截短)".length, RunEvent.clip("x".repeat(RunEvent.MAX_FIELD + 1)).length)
    }

    @Test fun fieldCutDoesNotSplitEmoji() {
        // The emoji's high surrogate sits exactly at the cap; half of it would be written to the record as '?'.
        val s = "中".repeat(RunEvent.MAX_FIELD - 1) + "😀" + "文"
        assertEquals("中".repeat(RunEvent.MAX_FIELD - 1) + "…(已截短)", RunEvent.clip(s))
    }

    @Test fun resultCutDoesNotSplitEmoji() {
        val s = "x".repeat(RunEvent.MAX_RESULT - 1) + "😀" + "y"
        assertEquals("x".repeat(RunEvent.MAX_RESULT - 1) + "…(已截短,原长 ${s.length} 字)", RunEvent.clipResult(s))
    }
}
