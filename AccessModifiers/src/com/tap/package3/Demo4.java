package com.tap.package3;

import com.tap.package1.Demo1;
//Accessible different package
public class Demo4 {
	public static void main(String[] args) {
		Demo1 d1 = new Demo1();
		System.out.println(d1.a); //Public is accessible
//		System.out.println(d1.b); //Protected not accessible
//		System.out.println(d1.c); //Default not accessible
//		System.out.println(d1.d); //Private not accessible
	}
}
