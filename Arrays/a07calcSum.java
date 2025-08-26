//Problem Statement: Given an array, we have to find the sum of all the elements in the array.
public class a07calcSum {
    public void calcSum(int arr[]){
        int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        //     sum += arr[i];
        // }
        for (int i : arr) {
            sum += i;
        }
        System.out.println("Sum-"+sum);
    }
    public static void main(String[] args) {
        a07calcSum sum = new a07calcSum();
        int array[] = {1,2,1,1,5,1};
        sum.calcSum(array);
    }
}
