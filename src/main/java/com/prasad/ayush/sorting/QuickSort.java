package com.prasad.ayush.sorting;

import java.util.Scanner;

public class QuickSort {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array to be sorted : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at position " + i + " -----> ");
            arr[i] = sc.nextInt();
        }
        quickSort(arr, 0, n - 1);
        System.out.print("Sorted array ---------> ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int partitionIndex = findPartitionIndex(arr, low, high);
            quickSort(arr, low, partitionIndex - 1);
            quickSort(arr, partitionIndex + 1, high);
        }
    }

    private static int findPartitionIndex(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low + 1;
        int j = high;

        while (i <= j) {
            // Move i forward until we find element greater than pivot
            while (i <= high && arr[i] <= pivot) {
                i++;
            }
            // Move j backward until we find element smaller or equal to pivot
            while (j >= low && arr[j] > pivot) {
                j--;
            }
            // Swap if pointers haven't crossed
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot in correct position
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }
}
