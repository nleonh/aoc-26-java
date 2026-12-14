package aoc.java;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

public class PuzzleSix extends Puzzle {
    static private class Connection {
        int from;
        int to;

        public Connection(int f, int t) {
            this.from = f;
            this.to = t;
        }

        @Override
        public int hashCode() {
            return Objects.hash(from, to);
        }

        @Override
        public boolean equals(Object obj) {
            if (obj != null && obj instanceof Connection) {
                Connection other = (Connection) obj;
                return other.from == this.from && other.to == this.to;
            }
            return false;
        }
    }

    Set<Connection> plines;
    Set<Integer> nodes;

    PuzzleSix(String src) {
        super(src);

        this.parse();
    }

    private void parse() {
        this.nodes = new HashSet<>();
        this.plines = new HashSet<>();
        Common.streamLines(this.source).forEach(x -> {
            var parts = x.split(Pattern.quote("-"));
            var from = Integer.parseInt(parts[0]);
            var to = Arrays.stream(parts[1].split(",")).map(Integer::parseInt).toList();
            this.nodes.add(from);
            for (var toelem : to) {
                this.nodes.add(toelem);
                this.plines.add(new Connection(from, toelem));
                this.plines.add(new Connection(toelem, from));
            }
        });
    }

    int countConnected(int from) {
        int sum = 0;
        for (var c : this.plines) {
            if (c.from == from) {
                sum++;
            }
        }
        return sum;
    }

    private void djikstra(Map<Integer, Integer> reachable) {
        Set<Integer> unvisited = new HashSet<>(this.nodes);
        while (!unvisited.isEmpty()) {
            var next = reachable.entrySet().stream().filter(x -> unvisited.contains(x.getKey()))
                    .sorted((a, b) -> Integer.compare(a.getValue(), b.getValue())).findFirst().get();
            unvisited.remove(next.getKey());
            var distance = next.getValue() + 1;
            for (var c : this.plines) {
                if (c.from == next.getKey() && distance < reachable.get(c.to)) {
                    reachable.put(c.to, distance);
                }
            }
        }
    }

    @Override
    protected String solvePartA() throws Exception {
        var reachableFromCorner = new HashMap<Integer, Integer>();
        for (var node : this.nodes) {
            if (countConnected(node) == 2) {
                reachableFromCorner.put(node, 0);
            } else {
                reachableFromCorner.put(node, Integer.MAX_VALUE);
            }
        }
        this.djikstra(reachableFromCorner);
        var result = reachableFromCorner.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue())).mapToInt(x -> x.getKey()).findFirst().getAsInt();
        return Integer.toString(result);
    }

    @Override
    protected String solvePartB() throws Exception {
        // TODO Auto-generated method stub
        return null;
    }
}
