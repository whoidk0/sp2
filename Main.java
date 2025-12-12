package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Первое число: ");
        int a = sc.nextInt();
        System.out.print("Второе число: ");
        int b = sc.nextInt();
        System.out.println("Результат 1: " + add(a, b));
        System.out.println("Результат 2: " + array(a, b));
        System.out.println("Результат 3: " + degree(a, b));
    }

    public static int add(int a, int b) {
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }

    public static int array(int a, int b) {
        int[] arr = new int[b];
        int result = 0;
        for (int i = 0; i < b; i++) {
            arr[i] = a;
            result += arr[i];
        }
        return result;
    }

    public static int degree(int a, int b) {
        double result = Math.exp(Math.log(a) + Math.log(b));
        return (int)Math.round(result);
    }
}