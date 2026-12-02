package dev.chatmoderation.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DurationUtilTest {

    @Test
    void parsesCombinedUnitsWithWhitespaceAndUppercase() {
        assertEquals(5_400_000L, DurationUtil.parse(" 1H30M ").orElseThrow());
    }

    @Test
    void recognizesPermanentMutes() {
        assertEquals(DurationUtil.PERMANENT, DurationUtil.parse("perm").orElseThrow());
    }

    @Test
    void rejectsZeroInvalidUnitsAndOverflow() {
        for (String invalid : new String[] {"0s", "1h20", "2mo", "9999999999999999999w"}) {
            assertTrue(DurationUtil.parse(invalid).isEmpty(), invalid);
        }
    }

    @Test
    void roundsRemainingTimeUpToWholeSeconds() {
        assertEquals("1m 1s", DurationUtil.format(60_001L));
    }
}
