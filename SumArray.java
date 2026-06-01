//Program: Sum of Array Elements in Java

//Question
//Write a Java program to calculate the sum of all elements present in an array. The array elements should be taken as input from the user and the program should display the total sum.

public class SumArray {

    public static void main(String[] args) {

        System.out.println("=== Sum of Array Elements ===");

        int[] numbers = {11, 55, 45, 78, 89, 25, 75, 62, 51, 87, 23, 32, 55};

        long totalSum = calculateSum(numbers);

        System.out.println("Sum of Array Elements: " + totalSum);
    }

    public static long calculateSum(int[] numbers) {

        long sum = 0;
        int index = 0;

        while (index < numbers.length) {

            sum += numbers[index];
            index++;
        }

        return sum;
    }
}

//Explanation
//This program calculates the sum of all elements in an array. It traverses the array using a loop, adds each element to a variable named sum, and finally displays the total sum.