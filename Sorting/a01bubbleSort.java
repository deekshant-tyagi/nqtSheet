public class a01bubbleSort {
    static void swap(int arr[], int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void bubbleSort(int arr[]){
        int n = arr.length;
        // yeh loop ek kum chlega
        for(int i=0; i<n-1; i++){
            boolean flag = false;
            for(int j=0; j<n-i-1; j++){
                if (arr[j]>arr[j+1]) {
                    flag = true;
                    swap(arr,j,j+1);
                }
            }
            if (!flag) {
                break;
            }
        }
        //print array
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,5,2,3,7,6,9,3,5,7};
        bubbleSort(arr);
    }
}
