package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    private static int countOnes(int num) {
        String binary = Integer.toBinaryString(num);
        int count = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int bestPrimeNumber = -1;
        int numberOfOnes = -1;

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                int ones = countOnes(i);
                if (ones > numberOfOnes || (ones == numberOfOnes && i < bestPrimeNumber)) {
                    numberOfOnes = ones;
                    bestPrimeNumber = i;
                }
            }
        }

        if (bestPrimeNumber == -1) {
            System.out.println("Error");
        } else {
            System.out.println("Prime number: " + bestPrimeNumber);
            System.out.println("Binary: " + Integer.toBinaryString(bestPrimeNumber));
            System.out.println("Number of ones: " + numberOfOnes);
        }
    }
}