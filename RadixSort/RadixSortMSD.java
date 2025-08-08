package radixSort;

import java.util.Random;

public class RadixSortMSD {

    public static int[] generateArray(int size) {
        int[] arr = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100000);
        }
        return arr;
    }

    public static int getMaxValue(int[] array) {
        int maxValue = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
            }
        }
        return maxValue;
    }

    public static void radixSortMSD(int[] array) {
        int maxValue = getMaxValue(array);
        for (int exp = 1; maxValue/exp > 0; exp *= 10) {
            countingSort(array, exp);
        }
    }

    private static void countingSort(int[] array, int exp) {
        int[] output = new int[array.length];
        int[] count = new int[10];

     
        for (int i = 0; i < array.length; i++) {
            count[(array[i]/exp)%10]++;
        }


        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }


        for (int i = array.length - 1; i >= 0; i--) {
            output[count[(array[i]/exp)%10] - 1] = array[i];
            count[(array[i]/exp)%10]--;
        }

        for (int i = 0; i < array.length; i++) {
            array[i] = output[i];
        }
    }


    public static void main(String[] args) {
        int[] arr = generateArray(100000);
        long startTime = System.nanoTime();
        radixSortMSD(arr);
        long endTime = System.nanoTime();
        System.out.println("Sorted array is:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        long totalTime = (endTime - startTime) / 1000000;
        System.out.println("\n\nTotal runtime was " + totalTime + " ms.");
    }
}

