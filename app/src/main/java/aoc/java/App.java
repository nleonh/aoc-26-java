package aoc.java;

import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    private static void mainInner(String[] args) throws Exception {
        int puzzleId = Integer.parseInt(args[0]);
        String sourcePath = args[1];
        String fileContent = Files.readString(Path.of(sourcePath));
        Class<? extends Puzzle> puzzleClass = null;
        switch (puzzleId) {
            case 1 -> puzzleClass = PuzzleOne.class;
            case 2 -> puzzleClass = PuzzleTwo.class;
            case 3 -> puzzleClass = PuzzleThree.class;
            case 4 -> puzzleClass = PuzzleFour.class;
            case 5 -> puzzleClass = PuzzleFive.class;
            case 6 -> puzzleClass = PuzzleSix.class;
            default -> throw new IllegalArgumentException("This puzzle is not yet solved.");
        }
        Puzzle puzzle = puzzleClass.getDeclaredConstructor(String.class).newInstance(fileContent);
        puzzle.solve();
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            IO.println("Usage: App.java <puzzle> <input-file>");
            return;
        }
        try {
            mainInner(args);
        } catch (Exception e) {
            IO.println("Something went wrong.");
            e.printStackTrace();
        }
    }
}
