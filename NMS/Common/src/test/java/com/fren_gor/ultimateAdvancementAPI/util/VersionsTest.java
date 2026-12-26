package com.fren_gor.ultimateAdvancementAPI.util;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class VersionsTest {
    @Test public void mapsOnlyVerified264VersionsWithoutReplacing263() {
        assertEquals(List.of("26.3"), Versions.getNMSVersionsList("v26_3_R1"));
        assertEquals(List.of("26.4", "26.4.1"), Versions.getNMSVersionsList("v26_4_R1"));
        assertEquals("26.4-26.4.1", Versions.getNMSVersionsRange("v26_4_R1"));
        assertTrue(Versions.getSupportedVersions().containsAll(List.of("26.3", "26.4", "26.4.1")));
    }
}
