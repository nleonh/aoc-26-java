package aoc.java;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

public class PuzzleFive extends Puzzle {
    static abstract class Button {
        abstract long apply(long x);

        long apply2(long x) {
            long result = apply(x);
            String str = Long.toString(result);
            if (str.length() > 4) {
                return x;
            } else {
                return result;
            }
        }
    }

    PuzzleFive(String src) {
        super(src);
        this.parse();
    }

    List<Button> buttons;

    private static Button oct() {
        return new Button() {
            @Override
            long apply(long x) {
                String str = Long.toString(x, 8);
                return Long.parseLong(str);
            }
        };
    }

    private static Button bksp() {
        return new Button() {
            @Override
            long apply(long x) {
                return x / 10;
            }
        };
    }

    private static Button mul(long by) {
        return new Button() {
            @Override
            long apply(long x) {
                return x * by;
            }
        };
    }

    private static Button append(char what) {
        return new Button() {
            @Override
            long apply(long x) {
                return Long.parseLong(Long.toString(x) + Character.toString(what));
            }
        };
    }

    private static Button div(long what) {
        return new Button() {
            @Override
            long apply(long x) {
                return x / what;
            }
        };
    }

    private static Button replace(char from, char to) {
        return new Button() {
            @Override
            long apply(long x) {
                String str = Long.toString(x);
                String strn = str.replace(from, to);
                return Long.parseLong(strn);
            }
        };
    }

    private void parse() {
        this.buttons = Arrays.stream(this.source.trim().split(Pattern.quote(" "))).<Button>map(x -> {
            if (x.equals("[oct]")) {
                return oct();
            } else if (x.equals("[bksp]")) {
                return bksp();
            } else if (x.contains("*")) {
                return mul(Long.parseLong(Objects.toString(x.charAt(2))));
            } else if (x.contains("/")) {
                return div(Long.parseLong(Objects.toString(x.charAt(2))));
            } else if (x.contains("->")) {
                return replace(x.charAt(1), x.charAt(4));
            } else {
                return append(x.charAt(1));
            }
        }).toList();
    }

    @Override
    protected String solvePartA() throws Exception {
        Set<Long> reachable = new HashSet<>();
        for (var one : this.buttons) {
            final long s1 = one.apply(0);
            reachable.add(s1);
            for (var two : this.buttons) {
                final long s2 = two.apply(s1);
                reachable.add(s2);
                for (var three : this.buttons) {
                    final long s3 = three.apply(s2);
                    reachable.add(s3);
                }
            }
        }
        return Long.toString(reachable.stream().mapToLong(x -> x).sum());
    }

    private void solvePartBRec(Set<Long> reachable, long curval) {
        if (reachable.add(curval)) {
            for (var b : this.buttons) {
                solvePartBRec(reachable, b.apply2(curval));
            }
        }
    }

    @Override
    protected String solvePartB() throws Exception {
        Set<Long> reachable = new HashSet<>();
        solvePartBRec(reachable, 0);
        return Long.toString(reachable.stream().mapToLong(Long::longValue).sum());
    }
}
