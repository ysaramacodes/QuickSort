package heapSort;

import java.util.Arrays;

public class QuickSort {

	public static void sort(int [] arrayToSort) {
		// TODO Auto-generated method stub
		sort(arrayToSort,0,arrayToSort.length-1);
	}

	private static void sort(int[] arrayToSort, int low, int high) {
//		if(high <= low ) {
//			return;
//		}
		
		
		if(low < high) {
			int pivotIndex = partition(arrayToSort,  low, high);
			sort(arrayToSort, low,  pivotIndex-1);
			sort(arrayToSort, (pivotIndex+1),  high);
		}
		
	}

	private static int partition(int[] arrayToSort, int low, int high) {
		int pivotIndex = low;
		int pivotElement = arrayToSort[pivotIndex];
		int indexOfSmallerVals =low;
		for(int i= low +1; i<=high;i++) {
			if(arrayToSort[i]<pivotElement) {
				indexOfSmallerVals++;
				int temp = arrayToSort[i];
				arrayToSort[i]=arrayToSort[indexOfSmallerVals];
				
				arrayToSort[indexOfSmallerVals] = temp;
			}
			}
			int temp = arrayToSort[indexOfSmallerVals];
			arrayToSort[indexOfSmallerVals] =pivotElement;
			arrayToSort[low] = temp;
			return indexOfSmallerVals;
		
	}
	
	public static void main(String[] args) {
        int [] data = {10, 7, 8, 9, 1, 5};
        System.out.println("Unsorted Array: " + Arrays.toString(data));
        
        sort(data);
        
        System.out.println("Sorted Array: " + Arrays.toString(data));
    }

}
	

