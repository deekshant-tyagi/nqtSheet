public class a08avg {
    static double avg(int arr[]){
        double avg = 0;
        for (double ele : arr) {
            avg +=ele;
        }
        System.out.println(avg);
        return avg/arr.length;
    }
    public static void main(String[] args) {
        int array[] = {1,2,1,1,5,1};
        double average = avg(array);
        System.out.println(average);
    }
}
