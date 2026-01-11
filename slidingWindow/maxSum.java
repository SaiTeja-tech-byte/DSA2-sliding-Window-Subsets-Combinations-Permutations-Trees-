package slidingWindow;
//import java.util.*;
public class maxSum {
    public static int max(int arr[], int key){
      int maxSum=Integer.MIN_VALUE;
        int windowSum=0;
      for (int i = 0; i < key; i++) {
        windowSum+=arr[i];
      }
      maxSum=windowSum;
      for (int i = key; i < arr.length; i++) {
         windowSum+=arr[i]-arr[i-key];
          maxSum=Math.max(maxSum,windowSum);
      }
         return maxSum;
    }
    public static void main(String[] args) {
         int arr[]={2, 3, 5, 1, 8, 2, 9, 1};
         int key=3;
         int result=max(arr,key);
         System.out.println(result);
    }
}
