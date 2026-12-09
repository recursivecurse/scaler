package dsa.recursion;

public class SelectionSort {

    public static void main(String[] args) {

        int[] arr = { 5, 4, 3, 2, 1 };
        // selectionSort(arr);
        recursiveSelectionSort(arr,0);
        printArray(arr);

    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("\n");
    }

    public static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void selectionSort(int[] arr) {

        int n = arr.length;

        int index = 0;
        int minValue;
        int minIndex;

        while (index < n) {

            minIndex = index;
            minValue = arr[minIndex];
            for(int i=index;i<n;i++) { 
                if(arr[i] < minValue) 
                {
                    minValue = arr[i];
                    minIndex = i;
                }
            }
            swap(arr,index,minIndex);
            index += 1;
        }
    }

    public static void recursiveSelectionSort(int[] arr,int index) { 

        if(index == arr.length) return;

        int minIndex = index;
        int minValue = arr[minIndex];

        for(int i=index+1;i<arr.length;i++) { 

            if(arr[i] < minValue) { 
                minValue= arr[i];
                minIndex = i;
            }

        }
        swap(arr,index,minIndex);
        recursiveSelectionSort(arr, index+1);

    }
}
