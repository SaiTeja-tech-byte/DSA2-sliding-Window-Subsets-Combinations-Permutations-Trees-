import java.util.*;

public class CombinationSumII {

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 5};
        int target = 3;

        Arrays.sort(arr); // 🔴 MUST
        List<Integer> temp = new ArrayList<>();

        combinationSum2(0, target, arr, temp);
    }

    static void combinationSum2(int start, int target, int[] arr, List<Integer> temp) {

        if (target == 0) {
            System.out.println(temp);
            return;
        }

        for (int i = start; i < arr.length; i++) {

            // 🔴 skip duplicates at SAME LEVEL
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            // 🔴 pruning
            if (arr[i] > target) {
                break;
            }

            temp.add(arr[i]);
            combinationSum2(i + 1, target - arr[i], arr, temp);
            temp.remove(temp.size() - 1); // backtrack
        }
    }
}
