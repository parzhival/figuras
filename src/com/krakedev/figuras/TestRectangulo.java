package com.krakedev.figuras;

public class TestRectangulo {
	
	public static void main(String[] args) {
		
		Rectangulo rectangulo1 = new Rectangulo(4.5, 2.5);
	
		double perimetroR1 = rectangulo1.calcularPerimetro();
		double areaR1 = rectangulo1.calcularArea();
		
		System.out.println("Rectangulo 1");
		System.out.printf("El perimetro es: %.2f%n", perimetroR1);
		System.out.printf("El area es: %.2f%n", areaR1);
		System.out.println(" ");
		
		
		Rectangulo rectangulo2 = new Rectangulo(9.5, 6.5);
	
		double perimetroR2 = rectangulo2.calcularPerimetro();
		double areaR2 = rectangulo2.calcularArea();
		
		System.out.println("Rectangulo 2");
		System.out.printf("El perimetro es: %.2f%n", perimetroR2);
		System.out.printf("El area es: %.2f%n", areaR2);
		System.out.println(" ");
		
		
		Rectangulo rectangulo3 = new Rectangulo(6.5, 4.5);
		
		double perimetroR3 = rectangulo3.calcularPerimetro();
		double areaR3 = rectangulo3.calcularArea();
		
		System.out.println("Rectangulo 3");
		System.out.printf("El perimetro es: %.2f%n", perimetroR3);
		System.out.printf("El area es: %.2f%n", areaR3);
		System.out.println(" ");
		
	}

}
