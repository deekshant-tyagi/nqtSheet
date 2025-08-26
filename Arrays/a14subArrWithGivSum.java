public class a14subArrWithGivSum {
    static void subArrWithGivSum(int arr[], int target){
        for(int i=0; i<arr.length; i++){
            int sum = 0;
            for(int j=i; j<arr.length; j++){
                sum += arr[j];
                if (sum == target) {
                    System.out.println(i+" to "+j);
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,7,5}, target = 12;
        subArrWithGivSum(arr,target);
    }
}
