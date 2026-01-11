import java.util.*;

class Main {

    public static void main(String[] args) {

        int arr[] = {-1,0,1,2,-1,-4};
        threeSum(arr);
    }

    static void threeSum(int[] arr){

        int n = arr.length;
        Arrays.sort(arr);

        for(int i = 0; i < n; i++){

            // skip duplicates for i
            if(i > 0 && arr[i] == arr[i-1])
                continue;

            int l = i + 1;
            int r = n - 1;

            while(l < r){

                int sum = arr[i] + arr[l] + arr[r];

                if(sum == 0){
                    System.out.println(arr[i] + " " + arr[l] + " " + arr[r]);

                    l++;
                    r--;

                    // skip duplicates for l & r
                    while(l < r && arr[l] == arr[l-1]) l++;
                    while(l < r && arr[r] == arr[r+1]) r--;
                }
                else if(sum < 0){
                    l++;
                }
                else{
                    r--;
                }
            }
        }
    }
}
