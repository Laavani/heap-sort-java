/*

    Name:       Laavani Macharanda
    Date:       01/21/2025

*/

import java.util.ArrayList;
import java.util.Scanner;

public class MergeTemplate {
 
	/**
	*  Sorts any ArrayList of Comparable objects using Selection Sort.
	*
	* @param  list  reference to an array of integers to be sorted
	*/
	public void selectionSort(ArrayList <Comparable> list) {
		for(int end = 0; end < list.size()-1; end++) {
			int smallestIdx = list.size()-1;
			for(int i = list.size()-1; i >= end; i--) {
				if(list.get(i).compareTo(list.get(smallestIdx)) < 0) {
					smallestIdx = i;
				}
			}
			Comparable x = list.get(end);
			list.set(end, list.get(smallestIdx));
			list.set(smallestIdx, x);
		}
	}
 
	/**
	 *  Write a merge method to merge two sorted lists.
	 *
	 *  Preconditions: Lists A and B are sorted in nondecreasing order.
	 *  Action:        Lists A and B are merged into one list, C.
	 *  Postcondition: List C contains all the values from
	 *                 Lists A and B, in nondecreasing order.
	 */
	public void merge (ArrayList <Comparable> a, ArrayList <Comparable> b, ArrayList <Comparable> c) {
		int i = 0;
		int j = 0;
		while(i < a.size() && j < b.size()) {
			while(i < a.size() && a.get(i).compareTo(b.get(j)) < 0) {
				c.add(a.get(i));
				i++;
			}
			c.add(b.get(j));
			j++;
		}
		c.addAll(a.subList(i, a.size()));
		c.addAll(b.subList(j, b.size()));
	}

	/**
	*  Write a method to
	*    - Ask the user how many numbers to generate
	*    - Ask the user to enter the largest integer to generate
	*    - Initialize an ArrayList of random Integers from 1 to largestInt
	*	- Return the ArrayList
	*
	* @return  an ArrayList of size specified by the user filled
	*          with random numbers
	*/
	public ArrayList <Comparable> fillArray() {
		Scanner in = new Scanner(System.in);
		System.out.print("How many numbers to generate? ");
		int count = in.nextInt();
        System.out.println("");
		System.out.print("Enter the largest integer to generate: ");
		int num = in.nextInt();
		System.out.println("");
		ArrayList <Comparable> arr = new ArrayList <Comparable>();
		for(int i = 0; i < count; i++) {
			arr.add((int)(Math.random() * num) + 1);
		}
		return arr;
	}

	/**
	*  Write a method to print out the contents of the ArrayList
	*  in tabular form, 20 columns.  You can use the \t escape character
	*  or use printf to format using fields. Thus, you should go to the
	*  next line every 20 elements.
Example:
98	7	8	56	45	6	4	3	2	1	9	888	7	7	6	5	4	3	2	9
7	6	4	8	6	7	9	0	6	8	7	4	3	7	2	4	7	6	100	68
6	4	3	8	5	7	5	67	9	7

	*/
	public void screenOutput(ArrayList <Comparable> temp) {
		for(int i = 0; i < temp.size(); i++) {
			System.out.println(temp.get(i) + "\t");
			if((i+1) % 20 == 0) {
				System.out.println("\n");
			}
		}
	}
}

