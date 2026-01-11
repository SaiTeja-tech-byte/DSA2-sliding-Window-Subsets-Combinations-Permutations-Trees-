class Main{
    public static void main(String[] args) {
    int arr[] = {1,2,3,3};
    int K = 6;

    System.out.println(countSubsets(0, arr, K));
}
static int countSubsets(int idx, int[] arr, int target){

    // valid subset
    if(target == 0)
        return 1;

    // end of array
    if(idx == arr.length)
        return 0;

    int pick = 0;

    // pick
    if(arr[idx] <= target)
        pick = countSubsets(idx+1, arr, target-arr[idx]);

    // not pick
    int notPick = countSubsets(idx+1, arr, target);

    return pick + notPick;
}


}