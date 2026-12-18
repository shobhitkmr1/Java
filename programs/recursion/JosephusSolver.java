package recursion;

/**
 * Solves the Josephus circle elimination problem in O(n) time and O(1) space.
 */
public class JosephusSolver {

    /**
     * Returns the 1-based position of the final survivor among {@code n} people eliminating every {@code k}-th person.
     */
    public static int findSurvivor(int n, int k) {
        if (n <= 0 || k <= 0) {
            throw new IllegalArgumentException("n and k must be positive.");
        }
        int winnerZeroBased = 0;
        for (int size = 2; size <= n; size++) {
            winnerZeroBased = (winnerZeroBased + k) % size;
        }
        return winnerZeroBased + 1;
    }

    public static void main(String[] args) {
        System.out.println("Survivor(n=7, k=3): " + findSurvivor(7, 3));
    }
}
