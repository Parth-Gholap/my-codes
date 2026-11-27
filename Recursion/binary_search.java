package Recursion;

public class binary_search {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 44, 55, 66 };
        int target = 44;
        System.out.println(search(arr, target, 0, arr.length - 1));
    }

    static int search(int[] arr, int t, int s, int e) {

        if (s > e) {
            return -1;
        }

        int m = s + (e - s) / 2;

        if(arr[m] == t){
            return m;
        }

        if (arr[m] > t) {
            return search(arr, t, s, m - 1);
        }

        return search(arr, t, m + 1, e);

    }
}
