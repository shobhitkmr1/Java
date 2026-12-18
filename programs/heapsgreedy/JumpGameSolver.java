package heapsgreedy;

/**
 * Greedy O(n) solver for reachability and minimum jumps to the end of an array.
 */
public class JumpGameSolver {

    public static boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int furthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > furthest) return false;
            furthest = Math.max(furthest, i + nums[i]);
        }
        return true;
    }

    public static int minJumps(int[] nums) {
        if (!canJump(nums)) {
            return -1;
        }
        int jumps = 0;
        int currentEnd = 0;
        int furthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            furthest = Math.max(furthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = furthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        int[] sample = {2, 3, 1, 1, 4};
        System.out.println("canJump=" + canJump(sample) + ", minJumps=" + minJumps(sample));
    }
}
