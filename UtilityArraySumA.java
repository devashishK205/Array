//Program: Utility Class for Array Input in Java

//Question
//Write a Java utility program that accepts the size of an array from the user, takes array elements as input, stores them in an integer array, and returns the array for further processing.

import java.util.Scanner;

public class UtilityArraySumA {
    
        public static int[] inputArray(){
           Scanner sc = new Scanner(System.in);

            System.out.print("Enter thhe length of array : ");
            int elmsize = sc.nextInt();

            int[] nos = new int[elmsize];     //int[] num = new int[4]
            int i = 0;
            while(i < elmsize){
                System.out.print("Enter the number of array : ");
                nos[i] = sc.nextInt();
                i++;

                //sc.close();
            }
            return nos;
        }
   
    }
    

//Explanation
//This utility program creates an integer array of user-defined size. It accepts array elements from the user, stores them in the array, and returns the completed array so it can be used by other programs such as sum, search, maximum, minimum, or average calculations.