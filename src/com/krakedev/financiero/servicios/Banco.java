package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {

	private int ultimoCodigo;

	// constructor vacio

	public Banco() {

		this.ultimoCodigo = 1000;
	}

	// getter setters

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}

	public Cuenta crearCuenta(Cliente cliente) {
		String codigoStr = ultimoCodigo + "";
		ultimoCodigo++;

		Cuenta cuenta = new Cuenta(codigoStr);
		cuenta.setPropietario(cliente);
		cuenta.setTipo("A");

		return cuenta;
	}

	// metodo depositar

	public boolean depositar(double monto, Cuenta cuenta) {
		if (monto <= 0) {
			return false;
		}

		double nuevoSaldo = cuenta.getSaldoActual() + monto;
		cuenta.setSaldoActual(nuevoSaldo);
		return true;
	}

	// metodo retirar

	public boolean retirar(double monto, Cuenta cuenta) {
		if (monto <= 0) {
			return false;
		}

		if (monto > cuenta.getSaldoActual()) {
			return false;
		}

		double nuevoSaldo = cuenta.getSaldoActual() - monto;
		cuenta.setSaldoActual(nuevoSaldo);
		return true;
	}

	// metodo transferir

	public boolean transferir(Cuenta origen, Cuenta destino, double monto) {
		if (retirar(monto, origen)) {
			if (depositar(monto, destino)) {
				return true;
			} else {

				depositar(monto, origen);
				return false;
			}
		}
		return false;
	}
}
