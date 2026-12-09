package dsa.recursion;

public class BubbleSort {


    public static void main(String[] args) {

        System.out.println("Hello World");
        int[] arr = {5,4,3,2,1};
        // iterativeBubbleSort(arr);
        // printArray(arr);
        recursiveBubbleSort(arr,arr.length);
        printArray(arr);

    }

    public static void printArray(int[] arr) { 
        for(int i=0;i<arr.length;i++) 
        {
            System.out.print(arr[i] + " ");
        }
        System.out.print("\n");
    }
    public static void swap(int[] arr, int i, int j){

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void iterativeBubbleSort(int[] arr){

        int n = arr.length;
        for(int i=0;i < n;i++) { 
            for(int j=0;j<n-i-1;j++ ){ 

                if(arr[j] > arr[j+1]){
                    swap(arr,j,j+1);
                }
            }
        }
        
    }

    public static void recursiveBubbleSort(int[] arr, int n) { 

        if(n == 1) return ;

        for(int i=0;i<n-1;i++) { 

            if(arr[i] > arr[i+1]) { 
                swap(arr, i, i+1);
            }
        }

        recursiveBubbleSort(arr, n-1);
    }
}
