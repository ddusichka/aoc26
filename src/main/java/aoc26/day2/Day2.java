package aoc26.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Day2 {
    static final String COLORS = "roygbv";
    private String program = "";

    Day2(List<String> lines) {
        program = lines.stream().map(String::strip).collect(Collectors.joining());
    }

    static void main() throws IOException {
        Day2 day = new Day2(Files.readAllLines(Path.of("src/main/java/aoc26/day2/input.txt")));
        IO.println("Part 1 answer: " + day.part1());
        IO.println("Part 2 answer: " + day.part2());
    }

    static int getColorOffset(char color) {
        return COLORS.indexOf(color) + 1;
    }

    private long calculateDistanceTraveled(String program) {
        long currentPosition = 1;
        long distanceTraveled = 0;

        for (char letter : program.toCharArray()) {
            long step = Math.floorMod(getColorOffset(letter) - currentPosition - 1, 6L) + 1;
            distanceTraveled += step;
            currentPosition += step;
        }

        return distanceTraveled;
    }

    private long part1() {
        return calculateDistanceTraveled(program);
    }

    long part2() {
        // all waypoints of a single color should go together but we should optimize
        // the transitions between them
        List<Character> rankedLetters = List.of('r', 'v', 'b', 'g', 'y', 'o');
        Comparator<Character> rankComparator = Comparator.comparingInt(rankedLetters::indexOf);
        String sorted = program.chars()
                .mapToObj(c -> (char) c)
                .sorted(rankComparator)
                .map(String::valueOf)
                .collect(Collectors.joining());
        return calculateDistanceTraveled(sorted);
    }
}

