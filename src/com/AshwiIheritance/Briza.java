package com.AshwiIheritance;

public class Briza extends Car {
	
public  void speedbriza()
{
	System.out.println("speed of Briza:"+ "100");
}

Briza()
{
	System.out.println("this is a Brizaa constructor");
}

public static void main(String args[])
{
	
	
   Briza bz=new  Briza();
	bz.speedbriza();
	bz.start();
	bz.displaymodel();
	bz.sound();
}
}