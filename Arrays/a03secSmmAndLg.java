import java.util.*;

public class a03secSmmAndLg {
    // 1- sorting tech (Works when there are no duplicates elements)
    static void secSmLg(int arr[]) {
        if (arr.length == 0 || arr.length == 1) {
            System.out.println("Invalid Input");
            return;
        }
        Arrays.sort(arr);
        int secSmallest = 1;
        int secLg = arr.length - 2;
        System.out.println("Second Smallest element is - " + arr[secSmallest]);
        System.out.println("Second Largest element is - " + arr[secLg]);
    }

    // 2nd way
    public static void secondSmallest(int arr[]){
         if (arr.length == 0 || arr.length == 1) {
            System.out.println("Invalid Input");
            return;
        }
        int sml = Integer.MAX_VALUE;
        int secSml = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length; i++){
            if (arr[i]<sml) {
                secSml = sml;
                sml = arr[i];
            }else if(arr[i]<secSml && arr[i]!=sml){
                secSml = arr[i];
            }
        }
        System.out.println("Second Smalllest Ele - "+secSml);
    }
    public static void secondLargest(int arr[]){
         if (arr.length == 0 || arr.length == 1) {
            System.out.println("Invalid Input");
            return;
        }
        int lrg = Integer.MIN_VALUE;
        int secLrg = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if (arr[i]>lrg) {
                secLrg = lrg;
                lrg = arr[i];
            }else if(arr[i]>secLrg && arr[i]!=lrg){
                secLrg = arr[i];
            }
        }
        System.out.println("Second Largest Ele - "+secLrg);
    }

    public static void main(String[] args) {
        int arr1[] = { 1, 2, 4, 7, 7, 5 };
        int arr2[] = { 1 };
        int arr[] = {-1, -1, -2, -3, -3, 0};
        // int arr[] = {5, 5, 5, 5, 6};

        
        // secSmLg(arr2);
        // secSmLg(arr1);

        // secondSmallest(arr1);
        // secondLargest(arr1);
        // secondSmallest(arr2);
        // secondLargest(arr2);
        secondSmallest(arr);
        secondLargest(arr);
    }
}
