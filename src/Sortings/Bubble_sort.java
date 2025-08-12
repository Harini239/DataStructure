package Sortings;

public class Bubble_sort {

	public static void main(String[] args) {
		int[] arr = {5, 24, 4, 27, 12, 23, 10, 15};
        int n = arr.length;

     System.out.println("Original Array:");
     printArray(arr);
        
     for (int i = 0; i < n - 1; i++) {
       for (int j = 0; j < n - i - 1; j++) {
          if (arr[j] > arr[j + 1]) {                
                 int temp = arr[j];
                 arr[j] = arr[j + 1];
                 arr[j + 1] = temp;
                }
            }
        }
        System.out.println("\nSorted Array (Normal):");
        printArray(arr);
    }

    static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

       
       
