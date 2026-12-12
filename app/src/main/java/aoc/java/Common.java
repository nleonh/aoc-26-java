package aoc.java;

import java.util.stream.IntStream;
import java.util.stream.Stream;

class Common {
    public static Stream<String> streamLines(String input) {
        return input.trim().lines().filter(x -> !x.isBlank()).map(x -> x.trim());
    }

    public static IntStream streamLinesAsInts(String input) {
        return streamLines(input).mapToInt(x -> Integer.parseInt(x));
    }

    public static char[][] inputAs2dCharArray(String input) {
        var tmp = streamLines(input).map(x -> x.toCharArray());
        var t2 = tmp.toList();
        return t2.toArray(new char[0][0]);
    }
}
