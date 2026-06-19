package com.vardhan;

public class garbage {
   @Override
	protected void finalize() throws Throwable {
		
		super.finalize();
	
			System.out.println("finalize calledd....");
}

	void vardhan () {
		garbage g = new garbage();
		
	}
	
	public static void main(String[] args) {
		System.out.println("main method started...");
          garbage g = new garbage();
          garbage g1 = new garbage();
          garbage g2 = new garbage();
          g=null;//nullifying
          System.out.println(g);
          System.out.println(g1);
          System.out.println(g2);
          g1=g2;//re-assigning
          g1.vardhan();//object in method
          
          new garbage();//anonymous
          System.gc();
	}

}
