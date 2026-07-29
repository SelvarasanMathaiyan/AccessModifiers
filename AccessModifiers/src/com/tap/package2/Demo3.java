package com.tap.package2;

import com.tap.package1.Demo1;
//Access modifiers accessible for different package subclass (or) inherited class.
public class Demo3 extends Demo1{
	private void fun3() {
		System.out.println(a); //Public is accessible
		System.out.println(b); //Protected is accessible
//		System.out.println(c); //Default not accessible
//		System.out.println(d); //Private not accessible
	}
}
