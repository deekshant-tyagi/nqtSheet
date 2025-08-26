public class a02binarySearch {

    // binary Search
    static void binSearch(int arr[], int target) {
        int ans = -1;
        int st = 0;
        int end = arr.length - 1;
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (arr[mid] == target) {
                ans = mid;
                break;
            } else if (arr[mid] < target) {
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        if (ans == -1) {
            System.out.println("Element Not found");
        } else {
            System.out.println("Element found at -> " + ans);
        }
    }

    // FLbinarySearch
    static void FLbinSearch(int arr[], int target, boolean isFirst) {
        int ans = -1;
        int st = 0;
        int end = arr.length - 1;
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (arr[mid] == target) {
                ans = mid;
                if (isFirst) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }

            } else if (arr[mid] < target) {
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        if (ans == -1) {
            System.out.println("Element Not found");
        } else {
            System.out.println("Element found at -> " + ans);
        }
    }

    // for all occurence
    // print last - Start + 1

    // floor and ceil using only 1bs
    static void floorCeil(int arr[], int target) {
        int st = 0;
        int end = arr.length - 1;
        int floor = -1;
        int ceil = arr.length;
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (arr[mid] == target) {
                System.out.println("Floor -> " + arr[floor] + " Ceil-> " + arr[ceil]);
                return;
            } else if (arr[mid] < target) {
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        ceil = st;
        floor = end;
        if (floor == -1) {
            System.out.println("floor not found");
            System.out.println("Ceil found at -" + arr[ceil]);
        } else if (ceil == arr.length) {
            System.out.println("Ceil not found");
            System.out.println("Floor found at -" + arr[floor]);
        } else {
            System.out.println("Floor -> " + arr[floor] + " Ceil-> " + arr[ceil]);
        }
    }

    public static void main(String[] args) {
        int arr[] = { 2, 5, 7, 11, 45, 87, 90 };
        // binSearch(arr, 11);
        // FLbinSearch(arr, 11, true);
        // FLbinSearch(arr, 11, false);
        floorCeil(arr, 12);
    }
}
