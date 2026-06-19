package com.vardhan;

public class yash {
	 public static void method1() {
		 
		 System.out.println("method..1");
		 yash y= new yash();
		 y.method2();
		 
	 }
	 
	 void method2() {
		 System.out.println("method..2");
		 method3();
		 
	 }
	 
 public static void method3() {
		 
		 System.out.println("method..3");
		 yash y= new yash();
		 y.method4();
		 
	 }
	 
 
 void method4() {
	 System.out.println("method..4");
	 method5();
	 }
 
 public static void method5() {
	 System.out.println("method..5");
	 yash y= new yash();
	  y.method6();
 }
 void method6() {
	 System.out.println("method..6");
	 method7();
 }
 public static void method7() {
	 System.out.println("method..7");
	 yash y = new yash();
	 y.method8();
	 
 }
 void method8() {
	 System.out.println("method..8");
	
	 
 }
	 
	
 
public static void main(String[] args) {
		System.out.println("Main method started:");
		method1();
		
	}

}
