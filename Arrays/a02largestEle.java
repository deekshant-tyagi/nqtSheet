import java.util.*;
public class a02largestEle {

    public static void main(String[] args) {
        int arr[] = {1,4,2,4,6,4,5,53,3,5,6,4,3};
        // 1 using sorting
        Arrays.sort(arr);
        System.out.println(arr[arr.length-1]);

        //2nd way - using max var
        int max = arr[0];
        for(int i = 1; i<arr.length; i++){
            if (max<arr[i]) {
                max = arr[i];
            }
        }
        System.out.println("MAx value is - "+max);
    }
}
