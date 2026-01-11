package slidingWindow;
import java.util.*;
public class FirstNegativeNumber {

public static List<Integer> FirstNeg(int arr[],int k){
    List<Integer> list=new ArrayList<>();
    Queue<Integer> q=new LinkedList<>();
    HashMap<Integer,Integer> map=new HashMap<>();
    for (int i = 0; i < k; i++) {
        map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        if(arr[i]<0){
            q.add(i);
        }
    }
     list.add(q.isEmpty() ? 0 : arr[q.peek()]);

    for (int i = k; i < arr.length; i++) {
        int left=arr[i-k];
        map.put(left,map.get(left)-1);
        if(map.get(left)==0) map.remove(left);
        while(!q.isEmpty()&& q.peek()<=i-k){
            q.poll();
        }
        map.put(arr[i],map.getOrDefault(arr[i],0 )+1);
        if(arr[i]<0){
            q.add(i);
        }
        list.add(q.isEmpty() ? 0 : arr[q.peek()]);
    }
    return list;
}

    public static void main(String[] args) {
       int  arr[] = {12, -1, -7, 8, -15, 30, 16, 28};
        int  k = 3;
        List<Integer> result= FirstNeg(arr,k);
        System.out.println(result);
    }
}
