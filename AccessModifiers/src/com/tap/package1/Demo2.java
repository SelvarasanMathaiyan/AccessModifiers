package com.tap.package1;
//Access modifiers accessible for same package within the subclass (or) inherited class.
public class Demo2 extends Demo1 {
	private void fun2() {
		System.out.println(a); //Public is accessible
		System.out.println(b); //Protected is accessible
		System.out.println(c); //Default is accessible
	//	System.out.println(d); //Private not accessible
	}
}
