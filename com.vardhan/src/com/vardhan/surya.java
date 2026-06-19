package com.vardhan;

public class surya {
	
	public static void method1() {
		System.out.println("method..1");
		method2();
	
	}
	public static void method2() {
		System.out.println("method..2");
		method3();
	}
	public static void method3() {
		System.out.println("method..3");
		surya s = new surya();
		s.method4();
		
	}
	
	void method4() {
		System.out.println("method..4");
		method5();
	}
	void method5() {
		System.out.println("method..5");
		method6();
	}
	void method6() {
		System.out.println("method..6");
	}
	

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
		
	
		
		}

	}


