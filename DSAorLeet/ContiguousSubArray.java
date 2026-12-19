import java.util.Arrays;

public class ContiguousSubArray {

    /**
     * Kadane's algorithm. O(n) time, O(1) space.
     * Returns {maxSum, startIndex, endIndex} (indexes inclusive).
     * On ties, the earliest, then shortest, subarray is returned.
     *
     * @throws IllegalArgumentException if nums is null or empty
     */
    public static int[] maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("nums must contain at least one element");
        }

        int current = nums[0];
        int best = nums[0];
        int currentStart = 0;
        int bestStart = 0;
        int bestEnd = 0;

        for (int i = 1; i < nums.length; i++) {
            // Extending only helps if the running sum is positive; otherwise restart here.
            if (current < 0) {
                current = nums[i];
                currentStart = i;
            } else {
                current += nums[i];
            }

            if (current > best) {
                best = current;
                bestStart = currentStart;
                bestEnd = i;
            }
        }
        return new int[]{best, bestStart, bestEnd};
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, int[] nums, int sum, int start, int end) {
        int[] expected = {sum, start, end};
        int[] actual = maxSubArray(nums);
        if (Arrays.equals(expected, actual)) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
    }

    private static void checkThrows(String name, int[] nums) {
        try {
            maxSubArray(nums);
            failed++;
            System.out.println("FAIL " + name + " expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("PASS " + name);
        }
    }

    public static void main(String[] args) {
        // Positive cases
       // check("all positive", new int[]{1, 2, 3, 4}, 10, 0, 3);
        //check("positive with zeros", new int[]{0, 3, 0, 4, 0}, 7, 0, 3);

        // Negative cases
       // check("all negative", new int[]{-3, -1, -2}, -1, 1, 1);
        //check("all negative, max at start", new int[]{-1, -2, -3}, -1, 0, 0);
        //check("all negative, max at end", new int[]{-3, -2, -1}, -1, 2, 2);

        // Mixed cases
        check("example from problem", new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6, 3, 6);
        /*check("subarray at start", new int[]{5, 4, -10, 1, 2}, 9, 0, 1);
        check("subarray at end", new int[]{-5, -4, 1, 2, 3}, 6, 2, 4);
        check("whole array", new int[]{2, -1, 2, 3}, 6, 0, 3);
        check("restart after large negative", new int[]{3, -10, 4, 5}, 9, 2, 3);
        check("tie keeps earliest", new int[]{3, -10, 3}, 3, 0, 0);
        check("all zeros", new int[]{0, 0, 0}, 0, 0, 0);

        // Edge cases
        check("single positive", new int[]{7}, 7, 0, 0);
        check("single negative", new int[]{-7}, -7, 0, 0);
        check("single zero", new int[]{0}, 0, 0, 0);
        check("two elements", new int[]{-1, 2}, 2, 1, 1);
        checkThrows("empty array", new int[]{});
        checkThrows("null array", null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);*/
        if (failed > 0) {
            System.exit(1);
        }
    }
}
