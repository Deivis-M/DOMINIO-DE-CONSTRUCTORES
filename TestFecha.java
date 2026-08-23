package com.krakedev;

public class TestFecha {

	public static void main(String[] args) {
		System.out.println("-------------------------Primera Fecha------------------------");
		Fecha f1 = new Fecha (1,5,1990) ;			
		System.out.println("Año: "+ f1.getAnio());
		System.out.println("Mes: "+ f1.getMes());
		System.out.println("Dia: "+ f1.getDia());
		System.out.println("-------------------------Segunda Fecha------------------------");
		Fecha f2 = new Fecha (15,12) ;			
		System.out.println("Año: "+ f2.getAnio());
		System.out.println("Mes: "+ f2.getMes());
		System.out.println("Dia: "+ f2.getDia());
		System.out.println("-------------------------Tercera Fecha------------------------");
		Fecha f3 = new Fecha (25) ;			
		System.out.println("Año: "+ f3.getAnio());
		System.out.println("Mes: "+ f3.getMes());
		System.out.println("Dia: "+ f3.getDia());
		
	}

}
