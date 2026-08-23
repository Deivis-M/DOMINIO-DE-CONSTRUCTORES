package com.krakedev;

public class TestRestaurante {

	public static void main(String[] args) {
		System.out.println("==========Restaurante 1==========");
		Restaurante rest1 = new Restaurante("La esquina");
		System.out.println("Nombre: "+rest1.getNombre());
		System.out.println("Direccion: "+rest1.getDireccion());
		System.out.println("Calificacion: "+rest1.getCalificacion());
		
		System.out.println("==========Restaurante 2 : Cre==========");
		Restaurante rest2 = new Restaurante("Sabor Andino", 4.2);
		System.out.println("Nombre: "+rest2.getNombre() );
		System.out.println("Direccion: "+rest2.getDireccion());
		System.out.println("Calificacion: "+rest2.getCalificacion());
		
		System.out.println("==========Restaurante 3==========");
		Restaurante rest3 = new Restaurante("Chifa","Calle Sucre 10",4.5);
		System.out.println("Nombre: "+rest3.getNombre() );
		System.out.println("Direccion: "+rest3.getDireccion());
		System.out.println("Calificacion: "+rest3.getCalificacion());
		
	}

}
