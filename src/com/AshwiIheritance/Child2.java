package com.AshwiIheritance;

public class Child2 extends Child1 {
static {
	System.out.println("static child2 block ");
}
{
	System.out.println("instance child2 block");
}
Child2()
{
	System.out.println(" child2 constructor block");
}
}



