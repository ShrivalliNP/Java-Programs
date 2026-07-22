import java.util.Arrays;

public class binarysearch1 {

	


		    public static void main(String[] args) {

		        int[] arr = {10, 20, 30, 23, 34, 5}; // Unsorted array

		        int key = 23;

		        // Step 1: Sort the array before applying binary search

		        Arrays.sort(arr); // Now: {5, 10, 20, 23, 30, 34}

		        int low = 0;

		        int high = arr.length - 1;

		        boolean found = false;

		        while (low <= high) {

		            int mid = low + (high - low) / 2;

		            if (arr[mid] == key) {

		                System.out.println("Key " + key + " found at index " + mid);

		                found = true;

		                break;

		            } else if (arr[mid] < key) {

		                low = mid + 1;

		            } else {

		                high = mid - 1;

		            }

		        }

		        if (!found) {

		            System.out.println("Key " + key + " not found in the array.");

		        }

		    }

		}
		 