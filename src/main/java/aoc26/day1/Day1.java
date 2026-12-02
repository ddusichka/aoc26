package aoc26.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 {
    private final HashMap<Integer, Integer> counts = new HashMap<>();

    Day1(List<String> lines) {
        for (String line : lines) {
            for (String token : line.trim().split("\\s+")) {
                if (!token.isEmpty()) {
                    counts.merge(Integer.parseInt(token), 1, Integer::sum);
                }
            }
        }
    }

    static void main() throws IOException {
        Day1 day = new Day1(Files.readAllLines(Path.of("src/main/java/aoc26/day1/input.txt")));
        IO.println("Part 1 answer: " + day.part1());
        IO.println("Part 2 answer: " + day.part2());
    }

    static int multiply(List<Integer> set) {
        return set.stream().reduce((a, b) -> a * b).orElse(0);
    }

    private List<Integer> sortAndLimit(boolean sortAscending, int limit) {
        Comparator<Map.Entry<Integer, Integer>> comparator = sortAscending
                ? Map.Entry.comparingByValue()
                : Map.Entry.comparingByValue(Comparator.reverseOrder());

        return counts.entrySet().stream()
                .sorted(comparator).limit(limit)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    int part1() {
        List<Integer> top3 = sortAndLimit(false, 3);
        return multiply(top3);
    }

    int part2() {
        List<Integer> bottom3 = sortAndLimit(true, 3);
        return multiply(bottom3);
    }
}

