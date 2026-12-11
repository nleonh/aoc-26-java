package aoc.java;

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
        // TODO Auto-generated method stub
        return null;
    }
}
