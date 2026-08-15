package com.krakedev.figuras;

public class Rectangulo {
	
	public double base;
	public double altura;
	
	public Rectangulo(double base, double altura) {
		this.base = base;
		this.altura = altura;
	}
	
	public double calcularPerimetro() {		
		double perimetro = ( base * 2) + ( altura * 2);
		return perimetro;		
	}
	
	public double calcularArea() {
		double area = base * altura;
		return area;
	}

}
