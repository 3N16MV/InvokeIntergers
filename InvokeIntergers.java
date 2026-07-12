//Programmer: Alexis Lariviere
//ID:900647089
//Module: 3 Problem 2
//Date: 07/12/2026
//Email Address: t.lariviere7089.nu.edu
//Class: CSC262
//The purpose of this program is to read the input of the interger array values and invoke sumWithoutLargest method displaying the sum of the resulting array and invoke swapLargestSmallest method displaying the sum of the resulting array. 

import java.util.Scanner;

public class InvokeIntergers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int sumWithoutLargest = sumWithoutLargest(arr);
        System.out.println("Sum without largest: " + sumWithoutLargest);

        swapLargestSmallest(arr);
        System.out.println("Array after swapping largest and smallest:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
//Method to calculate the sum of the array excluding the largest element
    public static int sumWithoutLargest(int[] arr) {
        if (arr.length == 0) return 0;
        int largest = Integer.MIN_VALUE;
        int sum = 0;

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
            sum += num;
        }
        return sum - largest;
    }
//Method to swap the largest and smallest elements in the array
    public static void swapLargestSmallest(int[] arr) {
        if (arr.length == 0) return;
        int largestIndex = 0;
        int smallestIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[largestIndex]) {
                largestIndex = i;
            }
            if (arr[i] < arr[smallestIndex]) {
                smallestIndex = i;
            }
        }

        // Swap the largest and smallest elements
        int temp = arr[largestIndex];
        arr[largestIndex] = arr[smallestIndex];
        arr[smallestIndex] = temp;
    }
}