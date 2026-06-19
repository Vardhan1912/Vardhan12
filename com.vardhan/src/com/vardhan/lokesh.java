package com.vardhan;

public class lokesh {
	
	void method1() {
		
	
		System.out.println("method..1");
		method2();
	
		
	}
	void method2() {
	
		System.out.println("method..2");
		method3();
	
		
	}
	void method3() {
		
		System.out.println("method..3");
		method4();
	
	}
	public static void method4() {
		
		System.out.println("method..4");
		method5();
	
		
	}
	public static void method5() {
		
		System.out.println("method..5");
		method6();

	}
	public static void method6() {
		System.out.println("method..6");
		
		
	}


	public static void main(String[] args) {
		System.out.println("main method started");
              lokesh l = new lokesh();
              l.method1();
	}
	

}
