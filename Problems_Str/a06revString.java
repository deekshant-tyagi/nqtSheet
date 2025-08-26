public class a06revString {
    static void revString(String str){
        char arr[] = str.toCharArray();
        int st = 0;
        int end = arr.length-1;
        while (st<end) {
            char temp = arr[end];
            arr[end] = arr[st];
            arr[st] = temp;
            st++;
            end--;
        }
        // System.out.println(arr);
        System.out.println(new String(arr));
    }
    public static void main(String[] args) {
        String str = "helloWorld";
        revString(str);
    }
}
