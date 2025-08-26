public class a01linearSearch {
    // Linear Search
    static void linearSearch(int arr[],int target){
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==target) {
                ans = i;
                break;
            }
        }
        if (ans == -1) {
            System.out.println("Element Not Found");
        }else{
            System.out.print("Element fount at index -> "+ans);
        }
    }

    // First Last Linear Search
    static void FLlinearSearch(int arr[],int target, boolean isLast){
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==target) {
                ans = i;
                if (isLast == false) {
                    break;
                }
            }
        }
        if (ans == -1) {
            System.out.println("Element Not Found");
        }else{
            System.out.print("Element fount at index -> "+ans);
        }
    }

    //Multi Linear Search
    static void multiLinSearch(int arr[],int target){
        int ans[] = new int[arr.length];
        int k = 0;
        for(int i=0; i<arr.length; i++){
            if (arr[i]==target) {
                ans[k] = i;
                k++;
            }
        }
        if (k==0) {
            System.out.println("Elements not found");
        }else{
            for(int i=0; i<k; i++){
                System.out.println("Element found at idx -> "+ans[i]);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {1,9,2,7,3,4,8,5,3};
        // linearSearch(arr,7);
        // FLlinearSearch(arr,3,false);
        // FLlinearSearch(arr,3,true);
        multiLinSearch(arr,3);
    }
}
