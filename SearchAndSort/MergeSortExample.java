import java.util.Arrays;

public class MergeSortExample
{
    // public static void main(String[] args)
    // {
    //     int[] numbers = {38, 27, 43, 3, 9, 82, 10};
    //     System.out.println("Before sorting: " + Arrays.toString(numbers));

    //     mergeSort(numbers);

    //     System.out.println("After sorting:  " + Arrays.toString(numbers));
    // }

    /**
     * Public entry method for Merge Sort.
     * Creates a single temporary array once so we don't allocate
     * new arrays during every recursive call.
     */
    public static void mergeSort(int[] arr)
    {
        int[] temp = new int[arr.length];
        mergeSortHelper(arr, 0, arr.length - 1, temp);
    }

    /**
     * Recursively splits the array range [from, to] in half,
     * sorts each half, and merges them back together.
     */
    private static void mergeSortHelper(int[] arr, int from, int to, int[] temp)
    {
        // Base case: when from >= to, the subarray has 0 or 1 element (already sorted)
        if (from < to)
        {
            int middle = (from + to) / 2;

            // 1. Recursively sort the left half [from ... middle]
            mergeSortHelper(arr, from, middle, temp);

            // 2. Recursively sort the right half [middle + 1 ... to]
            mergeSortHelper(arr, middle + 1, to, temp);

            // 3. Merge the two sorted halves together
            merge(arr, from, middle, to, temp);
        }
    }

    /**
     * Merges two adjacent sorted subarrays of arr:
     *   Left subarray:  arr[from ... mid]
     *   Right subarray: arr[mid + 1 ... to]
     */
    private static void merge(int[] arr, int from, int mid, int to, int[] temp)
    {
        int i = from;      // Pointer for the left subarray
        int j = mid + 1;   // Pointer for the right subarray
        int k = from;      // Pointer for the temporary array

        // Compare elements from both halves and copy the smaller one into temp
        while (i <= mid && j <= to)
        {
            if (arr[i] < arr[j])
            {
                temp[k] = arr[i];
                i++;
            }
            else
            {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // Copy any remaining elements from the left half (if right half finished first)
        while (i <= mid)
        {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // Copy any remaining elements from the right half (if left half finished first)
        while (j <= to)
        {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // Copy the merged, sorted slice from temp back into the original array
        for (k = from; k <= to; k++)
        {
            arr[k] = temp[k];
        }
    }
}