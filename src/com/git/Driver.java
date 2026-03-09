package com.git;

import java.math.BigInteger;

public class Driver {

	public static void main(String[] args) {
		for (int i=0; i<Integer.MAX_VALUE; i++) {
			System.out.println("Factorial of "+i+": "+factorial(i));
		}
	}
	
	public static BigInteger factorial(int num) {
		if (num <= 1) return new BigInteger("1");
		return new BigInteger(Integer.toString(num))
				.multiply(factorial(num-1));
	}

}
