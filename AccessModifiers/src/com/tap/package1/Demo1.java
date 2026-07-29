package com.tap.package1;
// Access modifiers accessible for same package and inside the same class.
public class Demo1 {
	public int a = 10;
	protected int b = 20;
	int c =30;
	private int d = 40;
	private void fun1() {
		System.out.println(a); //Public is accessible
		System.out.println(b); //Protected is accessible
		System.out.println(c); //Default is accessible
		System.out.println(d); //Private is accessible
	}
}
