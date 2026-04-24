package com.krakedev.financiero.entidades;

public class Cuenta {

	private String id;
	private double saldoActual;
	private String tipo;
	private Cliente propietario;

	// constructor
	
	

	public Cuenta(String id) {
		super();
		this.id = id;
		this.saldoActual = 0;
		this.tipo = "A";
		this.propietario = new Cliente();
	}

	// getters y setters
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public double getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(double saldoActual) {
		this.saldoActual = saldoActual;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Cliente getPropietario() {
		return propietario;
	}

	public void setPropietario(Cliente propietario) {
		this.propietario = propietario;
	}

	// metodo imprimir();

	public void imprimir() {

		System.out.println("------------------------");
		System.out.println("ID= " + id);
		System.out.println("Saldo Actual= " + saldoActual);
		System.out.println("Tipo=  " + tipo);
		System.out.println("Cedula Cliente= "+ propietario.getCedula());
	}

}
