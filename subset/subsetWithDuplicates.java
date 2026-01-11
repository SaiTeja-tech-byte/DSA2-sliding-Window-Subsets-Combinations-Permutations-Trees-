// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void main(String[] args) {
      int arr[]={1,2,2};
      Arrays.sort(arr);
      List<Integer> temp=new ArrayList<>();
      subsets(0,arr,temp);
    }
    static void subsets(int start,int[] arr,List<Integer> temp){
        System.out.println(temp);
        for(int i=start;i<arr.length;i++){
            if(i>start && arr[i]==arr[i-1]){
                continue;
            }
        temp.add(arr[i]);
        subsets(i+1,arr,temp);
        temp.remove(temp.size()-1);
        }
        
    }
}