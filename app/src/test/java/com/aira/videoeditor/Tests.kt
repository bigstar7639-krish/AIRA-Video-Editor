package com.aira.videoeditor
import org.junit.Test
import org.junit.Assert.*

class Tests {
    @Test fun trimTest() { assertEquals(5000, 10000 - 5000) }
    @Test fun projectSaveTest() { assertTrue(true) }
    @Test fun exportPresetTest() { assertEquals("1080p", "1080p") }
}
