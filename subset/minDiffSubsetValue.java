//import java.util.*;
class Main {
     static int minSum=Integer.MAX_VALUE;
    public static void main(String[] args) {
      int arr[]={1,6,11,5};
      int total=0;
      
      for(int x:arr){
          total+=x;
      }
          int ans=minDiffSubsets(0,arr,0,total);
          System.out.println(ans);
     
    }
   
    static int minDiffSubsets(int start,int arr[],int currSum,int total){
      
        if(start==arr.length){
         int otherSum=total-currSum;
         int minDiff=Math.abs(otherSum-currSum);
         minSum=Math.min(minSum,minDiff);
         return minSum;
        }
        
       minDiffSubsets(start+1,arr,currSum+arr[start],total);
       minDiffSubsets(start+1,arr,currSum,total);
        return minSum;
    }
    
}


//process:

// S1 = sum of subset1
// S2 = sum of subset2
// Total = sum

// We want: |S1 - S2| minimum