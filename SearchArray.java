//Program: Linear Search in Array Using Java

//Question
//Write a Java program to search for a given number in an array using Linear Search. The program should take a number from the user and display whether the number exists in the array or not.

import java.util.Scanner;

public class SearchArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Linear Search in Array ===");

        int[] numbers = {11, 55, 45, 78, 89, 25, 75, 62, 51, 87, 23, 32, 55};

        System.out.print("Enter a number to search: ");
        int target = sc.nextInt();

        boolean found = searchNumber(numbers, target);

        if (found) {
            System.out.println("Number found in the array.");
        } else {
            System.out.println("Number not found in the array.");
        }

        sc.close();
    }

    public static boolean searchNumber(int[] numbers, int target) {

        int index = 0;

        while (index < numbers.length) {

            if (numbers[index] == target) {
                return true;
            }

            index++;
        }

        return false;
    }
}

//Explanation --
//This program uses the Linear Search technique to find a number in an array. It checks each element one by one until the required number is found. If found, it returns true; otherwise, it returns false.