package recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Solves the Tower of Hanoi puzzle recursively and records the move sequence.
 */
public class TowerOfHanoi {

    /**
     * Returns the optimal sequence of disk moves to transfer {@code disks} from {@code from} to {@code to}.
     */
    public static List<String> solve(int disks, char from, char to, char aux) {
        if (disks < 0) {
            throw new IllegalArgumentException("Disk count cannot be negative.");
        }
        List<String> moves = new ArrayList<>();
        move(disks, from, to, aux, moves);
        return moves;
    }

    private static void move(int n, char from, char to, char aux, List<String> moves) {
        if (n == 0) {
            return;
        }
        move(n - 1, from, aux, to, moves);
        moves.add("Move disk " + n + ": " + from + " -> " + to);
        move(n - 1, aux, to, from, moves);
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 3;
        List<String> moves = solve(n, 'A', 'C', 'B');
        System.out.println("Total moves for " + n + " disks: " + moves.size());
        moves.forEach(System.out::println);
    }
}
