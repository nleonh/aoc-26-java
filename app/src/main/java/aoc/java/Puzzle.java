package aoc.java;

abstract class Puzzle {
    protected String source;

    public Puzzle(String src) {
        this.source = src;
    }

    public final void solve() throws Exception {
        IO.print("Solving part A ... ");
        String a = this.solvePartA();
        IO.println("done\nResult A: " + a);

        IO.print("Solving part B ... ");
        String b = this.solvePartB();
        IO.println("done\nResult B: " + b);
    }

    protected abstract String solvePartA() throws Exception;
    protected abstract String solvePartB() throws Exception;
}
