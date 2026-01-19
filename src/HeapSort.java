import java.util.ArrayList;
import java.util.Arrays;

public class HeapSort {

	public static void main(String[] args) {
		ArrayList<Integer> array = new ArrayList<Integer>(Arrays.asList(4, 1, 2, 3, 7, 6)); // createArr(16, 30)); 
		System.out.println("Unsorted: " + array.toString()); 
		//System.out.println("");
		heapSort(array);
		System.out.println("Sorted: " + array.toString());

	}
	
	public static void heapSort(ArrayList<Integer> arr) {
		//int count = 1;
		for(int end = arr.size()-1; end > 0; end--)  {
			heapify(arr, end);
			//System.out.println("Max Heap: " + arr.toString());
			swap(arr, 0, end);
			//System.out.println("");
			//System.out.println("Pass " + count + ": " + arr.toString());
			//System.out.println("");
			//count++;
		}
	}
	
	public static void swap(ArrayList<Integer> arr, int i, int j) {
		int x = arr.get(i);
		arr.set(i, arr.get(j));
		arr.set(j, x);
		//System.out.println("Swapped " + arr.get(j) + " and " + arr.get(i));
	}

	public static void heapify(ArrayList<Integer> arr, int end) { // bottom-up approach
		for(int i = ((end+1)/2)-1; i >= 0; i--) {
			int lc = i*2+1;
			int p = i;
			while(lc < end+1) {
				int rc = lc+1;
				if(rc < end+1) {
					if(arr.get(lc) > arr.get(rc)) {
						if(arr.get(lc) > arr.get(p)) {
							swap(arr, lc, p);
						}
					} else {
						if(arr.get(rc) > arr.get(p)) {
							swap(arr, rc, p);
						}
					}
				} else {
					if(arr.get(lc) > arr.get(p)) {
						swap(arr, lc, p);
					}
				}
				p = lc;
				lc = lc*2+1;
			}
		}
	}
	
	public static ArrayList<Integer> createArr(int size, int max) {
		ArrayList<Integer> arr = new ArrayList<Integer>();
		for(int i = 0; i < size; i++) {
			arr.add((int)(Math.random()*(max+1)));
		}
		return arr;
	}
}
