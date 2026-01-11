import java.util.*;

public class Combination {

    static void combine(int start, int[] arr, int k, List<Integer> temp) {

        // base condition
        if (temp.size() == k) {
            System.out.println(temp);
            return;
        }

        for (int i = start; i < arr.length; i++) {
            temp.add(arr[i]);              // pick
            combine(i + 1, arr, k, temp);  // move forward
            temp.remove(temp.size() - 1);  // backtrack
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int k = 2;
        combine(0, arr, k, new ArrayList<>());
    }
}
