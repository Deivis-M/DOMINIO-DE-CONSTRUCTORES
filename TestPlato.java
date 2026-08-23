package com.krakedev;

public class TestPlato {

	public static void main(String[] args) {
		System.out.println("================== Plato 1==================");
		Plato platoA= new Plato("Ensalada César",7.8);
		System.out.println("Nombre: "+platoA.getNombre());
		System.out.println("Tipo: "+platoA.getTipo());
		System.out.println("Precio: "+platoA.getPrecio());
		System.out.println("Disponible: "+platoA.getDisponible());
		System.out.println("================== Plato 2: Creado ==================");
		Plato platoB= new Plato("Flan de caramelo","Postre",true);
		System.out.println("Nombre: "+platoB.getNombre());
		System.out.println("Tipo:: "+platoB.getTipo());
		System.out.println("Precio: "+platoB.getPrecio());
		System.out.println("Disponible: "+platoB.getDisponible());
		System.out.println("================== Plato 3: Creado ==================");
		Plato platoC= new Plato("Dulces",false);
		System.out.println("Nombre: "+platoC.getNombre());
		System.out.println("Tipo: "+platoC.getTipo());
		System.out.println("Precio: "+platoC.getPrecio());
		System.out.println("Disponible: "+platoC.getDisponible());
		System.out.println("================== Plato 4: Creado ==================");
		Plato platoD= new Plato("Pizza","Comida chatara",10,true);
		System.out.println("Nombre: "+platoD.getNombre());
		System.out.println("Tipo: "+platoD.getTipo());
		System.out.println("Precio: "+platoD.getPrecio());
		System.out.println("Disponible: "+platoD.getDisponible());
	}

}
