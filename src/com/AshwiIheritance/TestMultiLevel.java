package com.AshwiIheritance;

class MultiLevel
{
public void m1()
{
	System.out.println("Hiiii");
}
}
     class SingleInheritanceChild1 extends MultiLevel
     {
    	 public void m2()
    	 {
    	 	System.out.println("Hello");
    	 }
     }
      class SingleInheritanceChild2 extends SingleInheritanceChild1
     {
    	 public void m3()
    	 {
    	 	System.out.println("Hello kaise ho");
    	 	
    	 }
     }
    	 	
    public class TestMultiLevel	 	
    {
    	public static void main(String[] args) {
    		
    		SingleInheritanceChild2 s= new SingleInheritanceChild2();//SingleInheritanceChild1 referace class ghetala tr SingleInheritanceChild2 method call karat nahi
    		//MultiLevel ml =new MultiLevel();
    		s.m1();
    		s.m2();
    		s.m3();
    		
		}

		
    }
    	 	
    	 