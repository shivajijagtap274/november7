package com.lambdaexpression;

public class AdditionTest {

	public static void main(String[] args) {
		Addition adds = (a,b) -> (a+b);
		System.out.println(adds.add(20,60));
	}
}
