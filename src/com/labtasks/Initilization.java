package com.labtasks;

public class Initilization {
	static int count;
	static {
		System.out.println(Thread.currentThread());
		System.out.println("static block--->" + count);

	}
	{
		System.out.println(Thread.currentThread());
		System.out.println("instance block--->" + count);
	}

	/**
	 * @param a
	 */
	static void display(int a) {
		System.out.println(a);
	}

	public static void main(String[] args) throws ClassNotFoundException {
		count = 100;
		new Initilization();
		System.out.println(Thread.currentThread());
		System.out.println(Class.forName("com.vcube.Initilization"));
		System.out.println("main block--->" + count);

		for (int i = 0; i < 1000; i++) {
			display(i);
		}
	}

}
