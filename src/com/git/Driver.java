package com.git;

import java.math.BigInteger;

public class Driver {

	public static void main(String[] args) {
		System.out.println("Factorial of 8975: " + factorial(8975));
	}
	
	public static BigInteger factorial(int num) {
		if (num <= 1) return new BigInteger("1");
		return new BigInteger(Integer.toString(num))
				.multiply(factorial(num-1));
	}

}
