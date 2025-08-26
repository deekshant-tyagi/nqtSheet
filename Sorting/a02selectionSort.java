public class a02selectionSort {
    static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void selecSort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minEle = arr[i];
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < minEle) {
                    minEle = arr[j];
                    minIdx = j;
                }
            }
            swap(arr, i, minIdx);
        }
        // print array
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 4, 2, 3, 9, 5, 8, 7, 6, 4 };
        selecSort(arr);
    }
}
