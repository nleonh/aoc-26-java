package aoc.java;

import java.util.HashMap;
import java.util.Map;

class PuzzleOne extends Puzzle {
    int[] numbers;
    Map<Integer, Integer> hm;

    public PuzzleOne(String src) {
        super(src);

        this.numbers = Common.streamLinesAsInts(src).toArray();
        this.hm = new HashMap<>();
    }

    private String impl(int sortingMultiplier) throws Exception {
        for (int i : this.numbers) {
            Integer newCount = 1 + this.hm.getOrDefault(i, 0);
            this.hm.put(i, newCount);
        }
        long result = this.hm.entrySet().stream()
                .sorted((a, b) -> sortingMultiplier * a.getValue().compareTo(b.getValue()))
                .mapToLong(x -> x.getKey()).limit(3).reduce(1, (a, b) -> a * b);
        return Long.toString(result);
    }

    @Override
    protected String solvePartA() throws Exception {
        return this.impl(-1);
    }

    @Override
    protected String solvePartB() throws Exception {
        return this.impl(1);
    }
}
