import java.util.*;

class Main {

    public static void main(String[] args) {

        int k = 3;
        int target = 7;

        List<Integer> temp = new ArrayList<>();
        combinationSum3(1, k, target, temp);
    }

    static void combinationSum3(int start, int k, int target, List<Integer> temp){

        if(temp.size() == k && target == 0){
            System.out.println(temp);
            return;
        }

        if(temp.size() > k || target < 0)
            return;

        for(int i = start; i <= 9; i++){

            temp.add(i);
            combinationSum3(i+1, k, target-i, temp);
            temp.remove(temp.size()-1); // backtrack
        }
    }
}
