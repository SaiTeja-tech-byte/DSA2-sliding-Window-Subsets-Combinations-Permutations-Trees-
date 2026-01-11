import java.util.*;

public class combination_Sum {
    public static void main(String[] args) {
        int arr[]={1,1,2,5};
        int start=0;
        int target=3;
        List<Integer> temp=new ArrayList<>();
        combination_Sum(start,target,arr,temp);

    }
    static void combination_Sum(int start,int target, int []arr,List<Integer> temp){
      if(target==0){
        System.out.println(temp);
        return;
      }
      if(target<0){
        return;
      }
      for(int i=start;i<arr.length;i++){
        if (i > start && arr[i] == arr[i-1]) continue;
        temp.add(arr[i]);
        combination_Sum(i, target-arr[i], arr, temp);
        temp.remove(temp.size()-1);
      }
    }
}
