import java.util.*;

public class SortColors {

public static void sortColors(int arr[]) {
    int largest = Integer.MIN_VALUE;
    for(int i=0; i<arr.length; i++) {
        largest = Math.max(largest, arr[i]);
    }
    int count[] = new int[largest+1];
    for(int i=0; i<arr.length;i++) {
        count[arr[i]]++;
    }

    int j=0;
    for(int i=0; i<count.length; i++) {
        while(count[i] >0) {
            arr[j] = i;
            j++;
            count[i]--;
        }
    }
    
}

public static void main(String args[]) {
    int arr[] = {2, 0, 2, 1, 1, 0};
    sortColors(arr);
    System.out.println("Sorted colour array : " + java.util.Arrays.toString(arr));
}
}