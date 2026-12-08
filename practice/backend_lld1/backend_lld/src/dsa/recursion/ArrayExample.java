package dsa.recursion;

import java.util.ArrayList;
import java.util.List;

public class ArrayExample {


    public static void main(String[] args) { 

        int[] arr = {1,2,6,5,6,9};
        int[] rArr = {5,6,1,2,3,4};
        List<Integer> list2 = new ArrayList<>();
        System.out.println(isArraySorted(arr, arr.length-1));
        findAllIndexes(arr,0,6);
        System.out.println(list);
        System.out.println(findAllIndexes2(arr, 0, 6, list2));
        System.out.println(findAllIndexes3(arr, 0, 6));
        System.out.println(bsRotated(rArr, 0, 5,6));
    }

    static boolean isArraySorted(int[] arr, int last ) { 

        if(last == 0) return true;

        if(arr[last] < arr[last-1]) { 
            return false;
        }

        return isArraySorted(arr, last-1);
    }

    static List<Integer> list = new ArrayList<>();

    static void findAllIndexes(int[] arr,int index,int value) { 

        if(index == arr.length) return;
        
        if(arr[index] == value){ 
            list.add(index);
        }

        findAllIndexes(arr, index+1, value);
    }

    static List<Integer> findAllIndexes2(int[] arr, int index, int value, List<Integer> list) { 

        if(index == arr.length) return list;

        if(arr[index] == value) { 
            list.add(index);
        }

        return findAllIndexes2(arr, index+1, value, list);
    }


    static List<Integer> findAllIndexes3(int[] arr, int index, int value) { 

        List<Integer> list = new ArrayList<>();
        if(index == arr.length) {
            return list;
        }
        
        if(arr[index] == value) list.add(index);
        
        List<Integer> list2 = findAllIndexes3(arr, index+1, value);
        list.addAll(list2);

        return list;
    }
    
    static boolean bsRotated(int[] arr, int start, int end, int value) { 

        if(start > end) return false;

        int mid = (start+end) >> 1;
        if(arr[mid] == value) return true;
        //left half is sorted
        if(arr[mid] >= arr[start]) { 

            if(arr[mid] > value && arr[start] <= value) return bsRotated(arr, start, mid-1, value);

            return bsRotated(arr,mid+1, end, value);
            
        }
        //right half is sorted
        else{
            if(arr[mid] < value && arr[end] >= value) return bsRotated(arr, mid+1, end, value);

            return bsRotated(arr, start, mid -1, value);

        }

        
        
    }

}
