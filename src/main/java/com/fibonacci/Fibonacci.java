package com.fibonacci;

public class Fibonacci {

    public static int[] generate(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Number of terms must be positive");
        }

        int[] series = new int[n];

        if (n >= 1) series[0] = 0;
        if (n >= 2) series[1] = 1;

        for (int i = 2; i < n; i++) {
            series[i] = series[i - 1] + series[i - 2];
        }

        return series;
    }
}
