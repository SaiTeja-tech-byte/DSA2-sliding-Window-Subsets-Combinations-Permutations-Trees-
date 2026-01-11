import java.util.*;

public class permutation {

    static void permute(int[] arr, boolean[] used, List<Integer> temp) {

        // base case
        if (temp.size() == arr.length) {
            System.out.println(temp);
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            if (used[i]) continue;   // already used → skip

            // pick
            used[i] = true;
            temp.add(arr[i]);

            permute(arr, used, temp);

            // backtrack
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        boolean[] used = new boolean[arr.length];
        permute(arr, used, new ArrayList<>());
    }
}
