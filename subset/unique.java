import java.util.*;

public class unique {
    static void subSet(int start,int arr[],List<Integer> temp){
        System.out.println(temp);  //print at every call to include all subsets

        for (int i = start; i < arr.length; i++) {
            if(i>start && arr[i]==arr[i-1]) continue; //skip duplicates
            //pick
            temp.add(arr[i]);
            subSet(i+1,arr,temp);
            //not pick
            temp.remove(temp.size()-1);
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3};
        Arrays.sort(arr);   
        List<Integer> temp=new ArrayList<>();
        subSet(0,arr,temp);
    }
}
