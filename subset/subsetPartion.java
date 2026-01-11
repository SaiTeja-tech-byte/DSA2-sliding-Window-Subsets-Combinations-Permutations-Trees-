//import java.util.*;
class Main {
    public static void main(String[] args) {
      int arr[]={1,5,11,5};
     System.out.println(CanPartionSum(arr));
     
    }
    static boolean CanPartionSum(int arr[]){
        int sum=0;
        for(int x:arr){
            sum+=x;
        }
        if(sum%2!=0){
            return false;
        }
        int target=sum/2;
       return subSetSum(0,arr,target);
    }
    
    static boolean subSetSum(int start,int arr[],int target){
        if(target==0){
            return true;
        }
        if(start==arr.length){
            return false;
        }
        
        if(arr[start]<=target){
            if(subSetSum(start+1,arr,target-arr[start])){
                return true;
            }
        }
        return subSetSum(start+1,arr,target);
    }
    
}