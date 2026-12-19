import java.util.Arrays;

public class MoveZeros {

 public int[] moveZeros(int[] nums) {
    int i = 0;

    for (int j = 0; j < nums.length; j++) {
        if (nums[j] != 0) {
            if (i != j) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
            i++;
        }
    }

    return nums;
}

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, int[] input, int[] expected) {
        int[] actual = new MoveZeros().moveZeros(input);
        if (Arrays.equals(expected, actual)) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        // Basic cases
        check("example from problem", new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0});
        check("zeros in the middle", new int[]{1, 0, 2, 0, 3}, new int[]{1, 2, 3, 0, 0});
        check("zeros at start", new int[]{0, 0, 1, 2}, new int[]{1, 2, 0, 0});
        check("zeros at end", new int[]{1, 2, 0, 0}, new int[]{1, 2, 0, 0});
        check("alternating", new int[]{0, 1, 0, 2, 0, 3}, new int[]{1, 2, 3, 0, 0, 0});

        // Order must be preserved
        check("no zeros keeps order", new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check("negatives keep order", new int[]{0, -1, 0, -2, 5}, new int[]{-1, -2, 5, 0, 0});
        check("duplicates keep order", new int[]{2, 0, 2, 0, 1, 1}, new int[]{2, 2, 1, 1, 0, 0});

        // Edge cases
        check("all zeros", new int[]{0, 0, 0}, new int[]{0, 0, 0});
        check("single zero", new int[]{0}, new int[]{0});
        check("single non-zero", new int[]{5}, new int[]{5});
        check("two elements, zero first", new int[]{0, 1}, new int[]{1, 0});
        check("two elements, zero last", new int[]{1, 0}, new int[]{1, 0});
        check("empty array", new int[]{}, new int[]{});

        // Must modify the input array in place
        int[] arr = {0, 1, 0, 3, 12};
        int[] result = new MoveZeros().moveZeros(arr);
        if (result == arr && Arrays.equals(arr, new int[]{1, 3, 12, 0, 0})) {
            passed++;
            System.out.println("PASS in place");
        } else {
            failed++;
            System.out.println("FAIL in place, arr=" + Arrays.toString(arr));
        }

        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    
}
