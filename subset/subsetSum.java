import java.util.*;
class Main {
    public static void main(String[] args) {
        int arr[]={1,2,3,7};
        int target=6;

        System.out.println(subsets(0, arr, target));
    }

    static boolean subsets(int start,int[] arr,int target){

        if(target==0)
            return true;

        if(start==arr.length)
            return false;

        // pick
        if(arr[start]<=target){
            if(subsets(start+1,arr,target-arr[start]))
                return true;
        }

        // not pick
        return subsets(start+1,arr,target);
    }
}
