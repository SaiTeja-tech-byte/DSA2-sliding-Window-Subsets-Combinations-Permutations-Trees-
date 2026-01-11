package slidingWindow;
//import java.util.*;
public class minSum {
    public static int min(int arr[], int key){
      int minSum=Integer.MAX_VALUE;    // maxsum starts with min value range 
        int windowSum=0;
        // loop for first windowSum
      for (int i = 0; i < key; i++) {
        windowSum+=arr[i];                     
      }
      minSum=windowSum;    
      // loop for adding new element into window and subtracting or shrinking window  other element at starting
      for (int i = key; i < arr.length; i++) {
         windowSum+=arr[i]-arr[i-key];
          minSum=Math.min(minSum,windowSum);
      }
         return minSum;
    }
    public static void main(String[] args) {
         int arr[]={4, 2, 10, 5, 2, 3, 6};
         int key=3;    // window size
         int result=min(arr,key);
         System.out.println(result);
    }
}
