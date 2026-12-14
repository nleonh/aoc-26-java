package aoc.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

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
    List<HashMap.Entry<Integer, Integer>> aResult;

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
        this.aResult = reachableFromCorner.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue())).toList();
        var result = this.aResult.get(0).getKey();
        return Integer.toString(result);
    }

    private IntStream streamNeighbours(int node) {
        return this.plines.stream().filter(tmp -> tmp.from == node).mapToInt(tmp -> tmp.to);
    }

    private int[] getRemainingNeighbours(int node, int[][] nodeIds) {
        return streamNeighbours(node).filter(x -> {
            for (var dima : nodeIds) {
                for (var dimb : dima) {
                    if (dimb == x)
                        return false;
                }
            }
            return true;
        }).toArray();
    }

    private void fillColumns(int[][] nodeIds, int startNode) {
        List<Integer> currentRow = new ArrayList<>(List.of(startNode));
        nodeIds[0][0] = startNode;
        for (int x = 1; x < nodeIds.length; x++) {
            var neighbours = this.getRemainingNeighbours(currentRow.getLast(), nodeIds);
            int neighbour = Arrays.stream(neighbours).filter(n -> this.streamNeighbours(n).count() < 4).findFirst()
                    .getAsInt();
            nodeIds[x][0] = neighbour;
            currentRow.add(neighbour);
        }
        for (int y = 1; y < nodeIds.length; y++) {
            for (int x = 0; x < nodeIds.length; x++) {
                int node = currentRow.get(x);
                int neighbour = this.getRemainingNeighbours(node, nodeIds)[0];
                nodeIds[x][y] = neighbour;
                currentRow.set(x, neighbour);
            }
        }
    }

    private String find2026(boolean cordSwap, int[][] nodeIds) {
        for (int x = 0; x < nodeIds.length; x++) {
            for (int y = 0; y < nodeIds.length; y++) {
                if (nodeIds[x][y] == 2026) {

                }
            }
        }
        throw new IllegalStateException();
    }

    @Override
    protected String solvePartB() throws Exception {
        int size = (int) Math.sqrt(this.nodes.size());
        var nodeIds = new int[size][size];
        for (int n : this.nodes) {
            if (this.countConnected(n) == 2) {
                this.fillColumns(nodeIds, n);
                break;
            }
        }
        int[][] cordsLocal = new int[3][0];
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (nodeIds[x][y] <= 3) {
                    cordsLocal[nodeIds[x][y] - 1] = new int[] { x, y };
                }
            }
        }
        int[][] actCords = new int[][] { { 47, 30 }, { 29, 59 }, { 56, 35 } };
        interface CordTransform {
            int transform(int value);
        }
        CordTransform[] transforms = new CordTransform[] {
                new CordTransform() {
                    public int transform(int value) {
                        return value;
                    };
                },
                new CordTransform() {
                    public int transform(int value) {
                        return nodeIds.length - 1 - value;
                    };
                }
        };
        for (var flip : new boolean[] { true, false }) {
            for (var t1 : transforms) {
                for (var t2 : transforms) {
                    int xoffset = 0;
                    int yoffset = 0;
                    boolean ready = false, valid = false, invalid = false;
                    for (int twotimes = 0; twotimes < 2; twotimes++) {
                        for (int x = 0; x < nodeIds.length; x++) {
                            for (int y = 0; y < nodeIds.length; y++) {
                                if (invalid) {
                                    break;
                                }
                                int flippedx = x;
                                int flippedy = y;
                                if (flip) {
                                    flippedx = y;
                                    flippedy = x;
                                }
                                int realx = t1.transform(flippedx);
                                int realy = t2.transform(flippedy);
                                if (ready) {
                                    realx += xoffset;
                                    realy += yoffset;
                                }
                                if (nodeIds[x][y] == 2026 && valid) {
                                    return Integer.toString(realx) + "," + Integer.toString(realy);
                                }
                                if (nodeIds[x][y] <= 3) {
                                    int realxdst = actCords[nodeIds[x][y] - 1][0];
                                    int realydst = actCords[nodeIds[x][y] - 1][1];
                                    if (ready) {
                                        if (realx == realxdst && realy == realydst) {
                                            valid = true;
                                        } else {
                                            invalid = true;
                                        }
                                    } else {
                                        xoffset = realxdst - realx;
                                        yoffset = realydst - realy;
                                        ready = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new IllegalStateException();
    }
}
