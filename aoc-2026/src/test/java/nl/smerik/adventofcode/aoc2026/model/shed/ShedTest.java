package nl.smerik.adventofcode.aoc2026.model.shed;

import nl.smerik.adventofcode.io.PuzzleInputParser;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShedTest {

    private final Shed shed = new Shed(PuzzleInputParser.parseToString(
            new ClassPathResource("input/day-01/example-01.txt")));

    @Test
    void testMultiplyThreeMostCommonIds() {
        assertEquals(186276L, shed.multiplyThreeMostCommonIds());
    }

    @Test
    void testFindThreeMostCommonIds() {
        assertEquals(Set.of(57, 43, 76), shed.findThreeMostCommonIds());
    }

    @Test
    void testMultiplyThreeLeastCommonIds() {
        assertEquals(193050L, shed.multiplyThreeLeastCommonIds());
    }

    @Test
    void testFindThreeLeastCommonIds() {
        assertEquals(Set.of(45, 78, 55), shed.findThreeLeastCommonIds());
    }
}
