package com.fibonacci;

public class FibonacciApp {

    public static void main(String[] args) {
        int n = 10;
        int[] series = Fibonacci.generate(n);

        System.out.println("Fibonacci Series:");
        for (int number : series) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
