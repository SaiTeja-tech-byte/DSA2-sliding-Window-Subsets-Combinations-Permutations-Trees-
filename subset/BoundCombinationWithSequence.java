import java.util.*;

public class BoundCombinationWithSequence {
    static void bound(int start,char arr[],int count[],List<Character> temp,int k){
        if(temp.size()==k){
            System.out.println(temp);
            return;
        }
        for (int i = start; i < count.length; i++) {
            if(count[i]==0) continue;
            temp.add(arr[i]);
            count[i]--;
            bound(i, arr, count, temp, k);
            temp.remove(temp.size()-1);
            count[i]++;
        }
    }
    public static void main(String[] args) {
        char arr[]={'A','B','C'};
        int count[]={3,1,2};
        int start=0;
        int k=2;
        List<Character> temp=new ArrayList<>();
        bound(start,arr,count,temp,k);
        
    }
}
