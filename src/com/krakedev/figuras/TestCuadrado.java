package com.krakedev.figuras;

public class TestCuadrado {

	public static void main(String[] args) {
		
		Cuadrado c1 = new Cuadrado(4.5);
				
		double perimetroC1 = c1.calcularPerimetro();
		double areaC1 = c1.calcularArea();
		
		System.out.println("Cuadrado 1");
		System.out.printf("Perimetro: %.2f%n" , perimetroC1);
		System.out.printf("Area: %.2f%n%n" , areaC1);
	
		
		Cuadrado c2 = new Cuadrado(6.5);
				
		double perimetroC2 = c2.calcularPerimetro();
		double areaC2 = c2.calcularArea();
		
		System.out.println("Cuadrado 2");
		System.out.printf("Perimetro: %.2f%n" , perimetroC2);
		System.out.printf("Area: %.2f%n%n" , areaC2);
		
		
		Cuadrado c3 = new Cuadrado(2.5);
				
		double perimetroC3 = c3.calcularPerimetro();
		double areaC3 = c3.calcularArea();
		
		System.out.println("Cuadrado 3");
		System.out.printf("Perimetro: %.2f%n" , perimetroC3);
		System.out.printf("Area: %.2f%n%n" , areaC3);
		
		
	}
	
	
}
