import java.util.Arrays;

public class Merger {

    static int[] bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    static int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) result[k++] = a[i++];
            else result[k++] = b[j++];
        }

        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {5, 2, 8, 1, 9};
        int[] arr2 = {3, 7, 4, 6, 0};

        bubbleSort(arr1);
        bubbleSort(arr2);

        int[] merged = merge(arr1, arr2);

        System.out.println("Array 1 sorted: " + Arrays.toString(arr1));
        System.out.println("Array 2 sorted: " + Arrays.toString(arr2));
        System.out.println("Merged result:  " + Arrays.toString(merged));
    }
}