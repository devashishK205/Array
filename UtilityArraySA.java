//Program: Input Elements in a 2D Array Using Java

//Question
//Write a Java program to accept the number of rows and columns from the user and store elements in a two-dimensional array (matrix) using nested loops.

import java.util.Scanner;

public class UtilityArraySA {

    public static int[][] twoDInput() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter the number of columns: ");
        int cols = sc.nextInt();

        int[][] numArr = new int[rows][cols];

        int i = 0;

        while (i < rows) {

            int j = 0;

            while (j < cols) {

                System.out.print(
                    "Enter element at Row "
                    + (i + 1)
                    + ", Column "
                    + (j + 1)
                    + ": "
                );

                numArr[i][j] = sc.nextInt();

                j++;
            }

            i++;
        }

        return numArr;
    }
}

//Explanation
//This program creates a two-dimensional array based on the number of rows and columns entered by the user. Using nested while loops, it takes input for each position in the matrix and stores the values in memory.