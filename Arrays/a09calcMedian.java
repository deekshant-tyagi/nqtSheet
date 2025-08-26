//Problem Statement: Given an unsorted array, find the median of the given array.
// The median of an array is the middle value when all the elements are arranged in sorted order.
// Check the number of elements (n):

// If n is odd → Median is the middle element.

// Example: {1, 3, 5} → middle = 3.

// If n is even → Median is the average of the two middle elements.

// Example: {1, 3, 5, 7} → middle elements = 3 and 5,
// median = (3 + 5) / 2 = 4.0.

import java.util.*;

public class a09calcMedian {
    static void calcMedian(int arr[]){
        int n = arr.length;
        Arrays.sort(arr);
        int mid = n/2;
        if (n%2==0) {
            int idx1 = mid-1;
            int idx2 = mid;
            System.out.println((double)(arr[idx1] + arr[idx2])/2);
        }else{
            System.out.println(arr[mid]);
        }
    }
    public static void main(String[] args) {
        // int arr[] = {2,5,1,7};
        int arr[] = {2,4,1,3,5};
        calcMedian(arr);
    }
}
