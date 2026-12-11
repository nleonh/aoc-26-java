package aoc.java;

import java.util.HashMap;
import java.util.Map;

class PuzzleTwo extends Puzzle {
    static private class World {
        private int i;
        static final String COLORS = "roygbv";

        public World() {
            this.i = 0;
        }

        public int increment() {
            this.i++;
            if (this.i == COLORS.length())
                this.i = 0;
            return this.i;
        }

        char charAfterNSteps(int steps) {
            return COLORS.charAt((this.i + steps) % COLORS.length());
        }

        public int goToChar(char c) {
            int t = 0;
            do {
                this.increment();
                t++;
            } while (COLORS.charAt(this.i) != c);
            return t;
        }
    }

    PuzzleTwo(String src) {
        super(src.trim());
    }

    @Override
    protected String solvePartA() throws Exception {
        long sum = 0;
        World w = new World();
        for (char c : this.source.toCharArray()) {
            sum += w.goToChar(c);
        }
        return Long.toString(sum);
    }

    @Override
    protected String solvePartB() throws Exception {
        long sum = 0;
        Map<Character, Integer> hm = new HashMap<>();
        for (char c : this.source.toCharArray()) {
            hm.put(c, 1 + hm.getOrDefault(c, 0));
        }
        World w = new World();
        for (int i = 0; i < this.source.length(); i++) {
            for (int steps = 6; steps > 0; steps--) {
                char instr = w.charAfterNSteps(steps);
                int instrleft = hm.getOrDefault(instr, 0);
                if (instrleft > 0) {
                    w.goToChar(instr);
                    sum += steps;
                    hm.put(instr, instrleft - 1);
                    break;
                }
            }
        }
        return Long.toString(sum);
    }
}
