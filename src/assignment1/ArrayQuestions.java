package assignment1;
import java.util.Random;
import java.util.Arrays;

public class ArrayQuestions {
    // Q1: Write a program to clone an array
    public static int[] cloneArray(int[] arr) {

        int[] clonedArray = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            clonedArray[i] = arr[i];
        }

        return clonedArray;
    }


    // Q3: Write a program in Java to remove a random element from an array
    public static int[] removeRandomElement(int[] arr) {

        if (arr == null || arr.length == 0) {
            return arr;
        }

        Random random = new Random();

        int randomIndex = random.nextInt(arr.length);

        int[] newArray = new int[arr.length - 1];

        for (int i = 0, j = 0; i < arr.length; i++) {

            if (i != randomIndex) {
                newArray[j] = arr[i];
                j++;
            }
        }

        return newArray;
    }


    // Main method for testing
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        // Testing Q1
        int[] cloned = cloneArray(numbers);

        System.out.println("Original Array: " + Arrays.toString(numbers));
        System.out.println("Cloned Array: " + Arrays.toString(cloned));

        // Testing Q3
        int[] removed = removeRandomElement(numbers);

        System.out.println("Array after removing random element: "
                + Arrays.toString(removed));
    }

}
