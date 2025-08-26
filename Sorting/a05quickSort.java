public class a05quickSort {
    static void quickSort(int arr[],int si,int ei){
        if (si>=ei) {
            return;
        }
        int pIdx = partition(arr,si,ei);
        quickSort(arr, si, pIdx-1);
        quickSort(arr, pIdx+1, ei);
    }
    static int partition(int arr[],int si,int ei){
        int i = si-1;
        int pivot = arr[ei];
        for(int j=si; j<ei; j++){
            if (arr[j]<pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;
    }
    static void printArr(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,7,3,5,2,9,6,7};
        quickSort(arr,0,arr.length-1);
        printArr(arr);
    }
}
