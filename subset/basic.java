import java.util.*;
public class basic {
     static void subset(int idx,int [] arr,List<Integer> temp){
        if(idx==arr.length){
            System.out.println(temp);
            return;
        }
        //pick
        temp.add(arr[idx]);
        subset(idx+1,arr,temp);
        //not pick
        temp.remove(temp.size()-1);
        subset(idx+1, arr, temp);
     }
    public static void main(String[] args) {
        int[] arr={1,2};
        int idx=0;
        List<Integer> temp=new ArrayList<>();
        subset(idx,arr,temp);
        }
      
    }

