package nl.smerik.adventofcode.aoc2026.day;

import nl.smerik.adventofcode.aoc2026.model.shed.Shed;
import nl.smerik.adventofcode.io.PuzzleInputParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Day01Service {

    private final Shed shed;

    public Day01Service(@Value("classpath:input/day-01.txt") Resource resource) {
        final List<String> lines = PuzzleInputParser.parseToString(resource);
        this.shed = new Shed(lines);
    }

    public long getSolutionPart1() {
        return shed.multiplyThreeMostCommonIds();
    }

    public long getSolutionPart2() {
        return shed.multiplyThreeLeastCommonIds();
    }
}
