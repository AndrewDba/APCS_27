/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();

		int[] numbers = new int[100];

		for(int i = 0; i < numbers.length; i++){
			numbers[i] = (int)(Math.random() * 100) + 1;
		}
		for(int i = 0; i < numbers.length; i++){
			System.out.println(numbers[i]);
		}
		System.out.println("The maximum of 1000 random numbers is: " + getArrayMax(numbers));
		System.out.println("The minimum of 1000 random numbers is: " + getArrayMin(numbers));
		System.out.println("The average of 1000 random numbers is: " + getArrayAverage(numbers));


		
	}
	public static int getArrayMin(int[] arr){
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] < min){
				min = arr[i];
			}
		}
		return min;
	}

	public static int getArrayMax(int[] arr){
		int max = Integer.MIN_VALUE;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] > max){
				max = arr[i];
			}
		}
		return max;
	}
	public static int getArrayAverage(int[] arr){
		int total = 0;
		for(int i = 0; i < arr.length; i++){
			total = total + arr[i];
		}
		return total * 1 / arr.length;
	}

}
