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
        long count = 0;
        for (int x = 0; x < this.mapWidth; x++) {
            for (int y = 0; y < this.mapHeight; y++) {
                if (!isCorner(x, y)) {
                    continue;
                }
                for (int rot = 0; x + rot < this.mapWidth; rot++) {
                    for (int w = 1; x + w < this.mapWidth; w++) {
                        int[][] cords = { { x + rot, y + w }, { x + w, y - rot }, { x + w + rot, y + w - rot } };
                        boolean ok = true;
                        for (int[] cord : cords) {
                            int cordX = cord[0];
                            int cordY = cord[1];
                            if (cordX < 0 || cordX >= this.mapWidth || cordY < 0 || cordY >= this.mapHeight
                                    || !isCorner(cordX, cordY)) {
                                ok = false;
                                break;
                            }
                        }
                        if (ok) {
                            count++;
                        }
                    }
                }
            }
        }
        return Long.toString(count);
    }
}
