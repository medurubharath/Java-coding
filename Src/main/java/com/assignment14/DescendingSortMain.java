package com.assignment14;

import java.util.Arrays;
interface DescendingSortable { void sort(int[] array); }
class QuickSort implements DescendingSortable {
    public void sort(int[] array) { quickSort(array, 0, array.length - 1); }
    private void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int pivot = a[high];
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (a[j] >= pivot) {
                    i++;
                    int temp = a[i]; a[i] = a[j]; a[j] = temp;
                }
            }
            int temp = a[i + 1]; a[i + 1] = a[high]; a[high] = temp;
            quickSort(a, low, i);
            quickSort(a, i + 2, high);
        }
    }
}
class MergeSort implements DescendingSortable {
    public void sort(int[] array) { mergeSort(array, 0, array.length - 1); }
    private void mergeSort(int[] a, int low, int high) {
        if (low >= high) return;
        int mid = (low + high) / 2;
        mergeSort(a, low, mid);
        mergeSort(a, mid + 1, high);
        int[] temp = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;
        while (i <= mid && j <= high) {
            if (a[i] >= a[j]) temp[k++] = a[i++];
            else temp[k++] = a[j++];
        }
        while (i <= mid) temp[k++] = a[i++];
        while (j <= high) temp[k++] = a[j++];
        for (int n = 0; n < temp.length; n++) a[low + n] = temp[n];
    }
}
public class DescendingSortMain {
    public static void main(String[] args) {
        int[] a = {5, 2, 8, 1, 3};
        int[] b = a.clone();
        new QuickSort().sort(a);
        new MergeSort().sort(b);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}
