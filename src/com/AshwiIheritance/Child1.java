package com.AshwiIheritance;

public class Child1 extends Parent  {
static {
	System.out.println("static child 1 block");
}
{
System.out.println(" instance child1 block");	
}
Child1()
{
	System.out.println(" child 1 constructor block");
}
}
