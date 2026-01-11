import java.util.*;
public class charsub {
     static void subset(int idx,char [] arr,List<Character> temp){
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
        char[] arr={'a','b','c'};
        int idx=0;
        List<Character> temp=new ArrayList<>();
        subset(idx,arr,temp);
        }
      
    }

