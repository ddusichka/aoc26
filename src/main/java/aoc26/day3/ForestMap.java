package aoc26.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ForestMap {

    private final Set<Point> treeLocations = new HashSet<>();

    ForestMap(List<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            char[] line = lines.get(i).trim().toCharArray();
            for (int j = 0; j < line.length; j++) {
                if (line[j] == '#') {
                    treeLocations.add(new Point(i, j));
                }
            }
        }
    }

    static void main() throws IOException {
        ForestMap forestMap = new ForestMap(Files.readAllLines(Path.of("src/main/java/aoc26/day3/input.txt")));
        IO.println("Part 1 answer:" + forestMap.part1());
        IO.println("Part 2 answer:" + forestMap.part2());

    }

    private int part1() {
        return countSquares(false);
    }

    private int part2() {
        return countSquares(true) / 4;
    }

    private int countSquares(boolean allowRotation) {
        int totalSquares = 0;
        for (Point a : treeLocations) {
            for (Point b : treeLocations) {
                if (a.equals(b)
                        || (!allowRotation && (a.row() != b.row() || b.col() < a.col()))) {
                    continue;
                }

                Point bottomLeft, bottomRight;
                int columnDelta = b.col() - a.col();
                if (allowRotation) {
                    int rowDelta = b.row() - a.row();
                    bottomLeft = new Point(a.row() - columnDelta, a.col() + rowDelta);
                    bottomRight
                            = new Point(b.row() - columnDelta, b.col() + rowDelta);
                } else {
                    bottomLeft = new Point(a.row() + columnDelta, a.col());
                    bottomRight = new Point(b.row() + columnDelta, b.col());
                }

                if (treeLocations.contains(bottomLeft) && treeLocations.contains(bottomRight)) {
                    totalSquares++;
                }
            }
        }

        return totalSquares;
    }

    record Point(int row, int col) {
    }
}

