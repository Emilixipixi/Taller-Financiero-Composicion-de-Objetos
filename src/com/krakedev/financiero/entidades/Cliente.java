package com.krakedev.financiero.entidades;

public class Cliente {
	
	private String cedula;
	private String nombre;
	private String apellido;
	
	//constructor vacio
	
	public Cliente() {}
	
	
	
	//constructores
	public Cliente(String cedula, String nombre, String apellido) {
		super();
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}


	//Getters setters
	public String getCedula() {
		return cedula;
	}


	public void setCedula(String cedula) {
		this.cedula = cedula;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellido() {
		return apellido;
	}


	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	
	
	//metodo imprimir();
	
		public void imprimir() {
			
			System.out.println("------------------------");
			System.out.println("ID= " + cedula);
			System.out.println("Saldo Actual= " + nombre);
			System.out.println("Tipo=  "+ apellido);
		}
		
	
	
	
	
	

}
