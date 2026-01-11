package slidingWindow;
import java.util.*;
public class maxSumWithDistinct {
    public static long max(int arr[], int key){
      long maxSum=Long.MIN_VALUE;
        long windowSum=0;
        HashMap<Integer,Integer> map=new HashMap<>();
/// this loop for first fixed window with distinct elements
      for (int i = 0; i < key; i++) {
         // adding every element in to map with 0 if not
      map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);   
        windowSum+=arr[i];
      }
      // checking any duplicates are there..! if there skips window
      if(map.size()==key){
        maxSum=Math.max(maxSum,windowSum);
      }

      for (int i = key; i < arr.length; i++) {
        int left=arr[i-key]; //left element removing or going out of window.
        map.put(left,map.get(left)-1); 
        if (map.get(left) == 0) map.remove(left); 
        windowSum-=left;     // subtracting left element from windowSum
       
        map.put(arr[i],map.getOrDefault(arr[i],0 )+1);    // adding new element into map
        windowSum+=arr[i];                                              //adding new element into windowSum
        if(map.size()==key){
        maxSum=Math.max(maxSum,windowSum);
      }

      }
         return (maxSum == Long.MIN_VALUE) ? 0 : maxSum;
    }
    public static void main(String[] args) {
         int arr[]={1,5,4,2,9,9,9};
         int key=3;
         long result=max(arr,key);
         System.out.println(result);
    }
}
