package com.vardhan;

public class rapo {

	void method1() 
	{
	method2();
		System.out.println("method..1");
	}

	void method2() {
		method3();
		System.out.println("method..2");
	}

	void method3() {
           method4();
		System.out.println("method..3");
	}

	void method4() {
          method5();
		System.out.println("method..4");
	}

	void method5() {
		method6();
		System.out.println("method..5");
	}

	void method6() {
		method7();
		System.out.println("method..6");
		
	}
	void method7() {
		method8();
		System.out.println("method..7");
		
	}
	void method8() {
		System.out.println("method..8");
	}
     
	public static void main(String[] args) {
		System.out.println(" ........main method started........ ");
		rapo r = new rapo();
		r.method1();
		
	}

}

