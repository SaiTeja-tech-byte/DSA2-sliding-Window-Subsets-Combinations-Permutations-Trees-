import java.util.*;

public class permutationWithDuplicates {

    static void permute(int[] arr, boolean[] used, List<Integer> temp) {

        // base case: permutation complete
        if (temp.size() == arr.length) { 
            System.out.println(temp);
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            // already used
            if (used[i]) continue;

            // skip duplicates
            if (i > 0 && arr[i] == arr[i - 1] && !used[i - 1]) continue;

            // choose
            used[i] = true;
            temp.add(arr[i]);

            // explore
            permute(arr, used, temp);

            // unchoose (backtrack)
            used[i] = false;
            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2};

        Arrays.sort(arr); // MUST
        boolean[] used = new boolean[arr.length];

        permute(arr, used, new ArrayList<>());
    }
}
