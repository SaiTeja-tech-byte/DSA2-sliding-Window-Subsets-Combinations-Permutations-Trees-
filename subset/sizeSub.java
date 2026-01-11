import java.util.*;
public class sizeSub {
    static void subset(int idx,int arr[],int k,List<Integer> temp){
        if(temp.size()==k){                   //when size of temp is equal to k
            System.out.println(temp);
            return;
        }
        if (idx==arr.length){    //base case
            return;
        }

        //pick 
        temp.add(arr[idx]);
        subset(idx+1,arr,k,temp);
        //not pick
        temp.remove(temp.size()-1);
        subset(idx+1, arr, k, temp);
                                                      // for (int i = idx; i < arr.length; i++) {
                                               //     //pick
                                                      //     temp.add(arr[i]);
                                                      //     subset(i+1,arr,k,temp);
                                                      //     //not pick
                                                      //     temp.remove(temp.size()-1);
                                                       // }

    }
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int k=2;
        List<Integer> temp=new ArrayList<>();
        subset(0,arr,k,temp);
    }
}
