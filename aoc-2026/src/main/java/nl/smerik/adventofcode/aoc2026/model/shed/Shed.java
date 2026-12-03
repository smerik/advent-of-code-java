package nl.smerik.adventofcode.aoc2026.model.shed;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Shed {

    private final Map<Integer, Integer> countByContainerId;

    public Shed(final List<String> containerIds) {
        countByContainerId = parseLines(containerIds);
    }

    private Map<Integer, Integer> parseLines(List<String> containerIds) {
        return containerIds.stream()
                .collect(Collectors.toMap(Integer::parseInt, id -> 1, Integer::sum));
    }

    public long multiplyThreeMostCommonIds() {
        return findThreeMostCommonIds().stream()
                .mapToLong(Integer::longValue)
                .reduce(1L, (a, b) -> a * b);
    }

    public Set<Integer> findThreeMostCommonIds() {
        return countByContainerId.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toUnmodifiableSet());
    }
}
