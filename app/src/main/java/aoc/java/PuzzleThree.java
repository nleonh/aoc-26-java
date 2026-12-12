package aoc.java;

public class PuzzleThree extends Puzzle {
    char[][] map;
    int mapWidth;
    int mapHeight;

    PuzzleThree(String src) {
        super(src);
        this.map = Common.inputAs2dCharArray(src);
        this.mapWidth = this.map[0].length;
        this.mapHeight = this.map.length;
    }

    boolean isCorner(int x, int y) {
        return this.map[y][x] == '#';
    }

    @Override
    protected String solvePartA() throws Exception {
        long count = 0;
        for (int x = 0; x < this.mapWidth; x++) {
            for (int y = 0; y < this.mapHeight; y++) {
                if (!isCorner(x, y)) {
                    continue;
                }
                for (int w = 1; x + w < this.mapWidth && y + w < this.mapHeight; w++) {
                    if (isCorner(x + w, y) && isCorner(x, y + w) && isCorner(x + w, y + w)) {
                        count++;
                    }
                }
            }
        }
        return Long.toString(count);
    }

    @Override
    protected String solvePartB() throws Exception {
        // TODO Auto-generated method stub
        return null;
    }
}
