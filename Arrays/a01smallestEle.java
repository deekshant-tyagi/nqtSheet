import java.util.*;
public class a01smallestEle {

    // find smallest ele
    static int findSmallestEle(int arr[]){
        int min = arr[0];
        for(int i=1; i<arr.length; i++){
            if (min>arr[i]) {
                min = arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        int arr1[] =  {2,5,1,3,0};
        int arr2[] = {8,10,5,7,9};
        
        System.out.println(findSmallestEle(arr1));
        System.out.println(findSmallestEle(arr2));

        //2nd way
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        System.out.println("Min Element is - "+arr1[0]);
        System.out.println("Min Element is - "+arr2[0]);
    }
}
