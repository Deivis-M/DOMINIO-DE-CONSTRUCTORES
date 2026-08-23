package com.krakedev;

public class Plato {
	
	private String nombre;
	private String tipo;
	private double precio;
	private boolean disponible;
	
	public Plato(String nombre, double precio) {
		this.nombre = nombre;
		this.precio = precio;
	}
	
	public Plato(String nombre , String tipo, boolean disponible) {
		this.nombre = nombre ;
		this.tipo = tipo ;
		this.disponible = disponible;
	}
	
	public Plato(String tipo , boolean disponible) {
		this.tipo = tipo;
		this.disponible = disponible;
	}
	
	public Plato(String nombre,String tipo,double precio,boolean disponible) {
		this.nombre =  nombre ;
		this.tipo = tipo ;
		this.precio = precio;
		this.disponible=disponible;
	}
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public boolean getDisponible() {
		return disponible;
	}
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	
}
