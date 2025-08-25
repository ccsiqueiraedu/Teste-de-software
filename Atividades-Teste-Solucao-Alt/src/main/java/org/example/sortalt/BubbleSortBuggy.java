package org.example.sortalt;

public class BubbleSortBuggy {
    public int[] sort(int[] arr) {
        if (arr == null) return null;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-1; j++) {
                if (arr[j] < arr[j+1]) { // BUG: deveria ser arr[j] > arr[j+1] para crescente
                    int tmp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = tmp;
                }
            }
        }
        return arr;
    }
}
