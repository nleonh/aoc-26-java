package aoc.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PuzzleFour extends Puzzle {
    char[][] lines;

    public PuzzleFour(String a) {
        super(a);

        this.lines = Common.streamLines(a).map(x -> x.toCharArray()).toArray((i) -> new char[i][0]);
    }

    @Override
    protected String solvePartA() throws Exception {
        long sum = 0;
        for (char[] line : lines) {
            for (int cost = 1;; cost++) {
                List<Character> instr = new ArrayList<>(Collections.nCopies(cost, '?'));
                boolean ok = true;
                for (int index = 0; index < line.length; index++) {
                    int instrIndex = index % cost;
                    char c = line[index];
                    if (c != '?') {
                        if (instr.get(instrIndex) == '?') {
                            instr.set(instrIndex, c);
                        } else if (instr.get(instrIndex) != c) {
                            ok = false;
                            break;
                        }
                    }
                }
                if (ok) {
                    sum += cost;
                    break;
                } else {
                    continue;
                }
            }
        }
        return Long.toString(sum);
    }

    @Override
    protected String solvePartB() throws Exception {
        List<Character> barcode = new ArrayList<>();
        for (var l : this.lines) {
            for (var c : l) {
                barcode.add(Character.valueOf(c));
            }
        }
        for (int cost = 1;; cost++) {
            List<Character> instr = new ArrayList<>(Collections.nCopies(cost, '?'));
            boolean ok = true;
            for (int index = 0; index < barcode.size(); index++) {
                int instrIndex = index % cost;
                char c = barcode.get(index);
                if (c != '?') {
                    if (instr.get(instrIndex) == '?') {
                        instr.set(instrIndex, c);
                    } else if (instr.get(instrIndex) != c) {
                        ok = false;
                        break;
                    }
                }
            }
            if (ok) {
                return Long.toString(cost);
            } else {
                continue;
            }
        }
    }
}
