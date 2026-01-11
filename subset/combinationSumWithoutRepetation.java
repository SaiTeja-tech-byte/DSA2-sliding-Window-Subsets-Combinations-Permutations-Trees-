import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={2,3,6,7};
        int sum=7;
        List<Integer> temp=new ArrayList<>();
        combinationSum(0,arr,sum,temp);
    }
  public static void combinationSum(int start,int arr[],int sum,List<Integer> temp){
        if(sum==0){
            System.out.println(temp);
            return;
        }
        if(start==arr.length || sum<0){
            return;
        }
        
        temp.add(arr[start]);
        combinationSum(start,arr,sum-arr[start],temp);
        temp.remove(temp.size()-1);
        combinationSum(start+1,arr,sum,temp);
    }
}