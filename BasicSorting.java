import java.util.*;
import java.util.Arrays;


public class BasicSorting {
    
    //bubbleSort
    public static void bubbleSort(int arr[]) {
        int n = arr.length;
        for(int i=0; i<n; i++) {
            for(int j=0; j<=n-2-i; j++) {
                if(arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }

            }
        }
     }
    

     //selectionSort
     public static void selectionSort(int arr[]) {
        int n = arr.length;
        for(int i=0; i<n-1; i++) {
            int minPos = i;
            for(int j=i+1 ; j<n; j++) {
                if(arr[j] < arr[minPos]) {
                    minPos = j;
                }
            }
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
     }

     //insertionSort
     //faced problems understanding the logic
     //couldn't code it myself - REVSIE
      public static void insertionSort(int arr[]) {
        int n = arr.length;
        for(int i=1; i<n; i++) {
            int curr = arr[i];
            int prev = i-1;
            //finding current pos to insert
            while(prev >=0 && arr[prev]>curr) { //imp part
                arr[prev + 1] = arr[prev]; 
                prev--;
            }
            //insertion
            arr[prev+1] = curr;
                }
            }

        //countingSort

        //again very tough, needs to be revised
        //couldn't hand code myself
        public static void countingSort(int arr[]) {
            int largest = Integer.MIN_VALUE;
            for(int i= 0; i<arr.length ; i++) {
                largest = Math.max(largest, arr[i]);
            }
                int count[]= new int[largest + 1];
                for(int i =0; i<arr.length; i++) {
                    count[arr[i]]++;
                }

                //sorting
                int j=0;
                for(int i=0; i<count.length; i++) {
                    while(count[i]>0){ 
                        arr[j] = i;
                        j++;
                        count[i]--;
            }
            }
        }


    public static void main(String args[]) {
        int arr1[] = {5, 4, 1, 3, 2};
        bubbleSort(arr1);
        System.out.println("Our Bubble Sorted Array : " + java.util.Arrays.toString(arr1));

        int arr2[] = {5, 4, 1, 3, 2};
        selectionSort(arr2);
        System.out.println("Our Selection Sorted Array : " + java.util.Arrays.toString(arr2));
    
        int arr3[] = {5, 4, 1, 3, 2};
        insertionSort(arr3);
        System.out.println("Our Insertion Sorted Array :" + java.util.Arrays.toString(arr3));

        //inbuiltSort
        int arr4[] = {5, 4, 1, 3, 2};
        Arrays.sort(arr4);
        System.out.println("Inbuilt Sorted : " + java.util.Arrays.toString(arr4));

        int arr5[] = {1,4, 1, 3, 2, 4, 3, 7};
        countingSort(arr5);
        System.out.println("Counting Sorted : " + java.util.Arrays.toString(arr5));

        
    }
}
                