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
        return multiply(findThreeMostCommonIds());
    }

    public Set<Integer> findThreeMostCommonIds() {
        return findThreeIds(Map.Entry.comparingByValue(Comparator.reverseOrder()));
    }

    public long multiplyThreeLeastCommonIds() {
        return multiply(findThreeLeastCommonIds());
    }

    public Set<Integer> findThreeLeastCommonIds() {
        return findThreeIds(Map.Entry.comparingByValue());
    }

    private Set<Integer> findThreeIds(final Comparator<Map.Entry<Integer, Integer>> byCount) {
        return countByContainerId.entrySet().stream()
                .sorted(byCount.thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toUnmodifiableSet());
    }

    private static long multiply(final Set<Integer> ids) {
        return ids.stream()
                .mapToLong(Integer::longValue)
                .reduce(1L, (a, b) -> a * b);
    }
}
