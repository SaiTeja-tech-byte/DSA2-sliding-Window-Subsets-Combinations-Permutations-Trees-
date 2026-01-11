package slidingWindow;
//import java.util.*;
public class maximumAvg {
    public static float maximumAvg(int arr[], int key){
      float maxAvg=Float.NEGATIVE_INFINITY;    // maxsum starts with min value range 
      float windowSum=0;
        float avg=0;
        // loop for first windowSum
      for (int i = 0; i < key; i++) {
        windowSum+=arr[i];                     
      }
      maxAvg=windowSum/key;    
      // loop for adding new element into window and subtracting or shrinking window  other element at starting
      for (int i = key; i < arr.length; i++) {
         windowSum+=arr[i]-arr[i-key];
         avg=windowSum/key;
        maxAvg=Math.max(maxAvg,avg);
      }
         return maxAvg;
    }
    public static void main(String[] args) {
         int arr[]={1, 12, -5, -6, 50, 3};
         int key=4;    // window size
         float result=maximumAvg(arr,key);
         System.out.println(result);
    }
}
