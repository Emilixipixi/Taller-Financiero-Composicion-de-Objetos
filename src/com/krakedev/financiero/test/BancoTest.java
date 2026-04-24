package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

@DisplayName("Pruebas de la clase Banco")
public class BancoTest {

	private Banco banco;
	private Cliente cliente1;
	private Cliente cliente2;
	private Cuenta cuenta1;
	private Cuenta cuenta2;

	@BeforeEach
	void setUp() {
		// Inicializar el banco
		banco = new Banco();
		
		// Crear clientes con datos
		cliente1 = new Cliente("1234567890", "Juan", "Pérez");
		cliente2 = new Cliente("0987654321", "María", "García");
		
		// Crear cuentas asociadas a los clientes
		cuenta1 = banco.crearCuenta(cliente1);
		cuenta2 = banco.crearCuenta(cliente2);
	}

	@Nested
	@DisplayName("Pruebas del método depositar")
	class DepositarTests {

		@Test
		@DisplayName("Debe depositar correctamente un monto válido")
		void testDepositarMontoValido() {
			// Arrange
			double montoDeposito = 500.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.depositar(montoDeposito, cuenta1);

			// Assert
			assertTrue(resultado, "El depósito debe retornar true");
			assertEquals(saldoInicial + montoDeposito, cuenta1.getSaldoActual(),
					"El saldo debe aumentar en el monto depositado");
		}

		@Test
		@DisplayName("Debe rechazar depósito de monto negativo")
		void testDepositarMontoNegativo() {
			// Arrange
			double montoDeposito = -100.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.depositar(montoDeposito, cuenta1);

			// Assert
			assertFalse(resultado, "El depósito debe retornar false con monto negativo");
			assertEquals(saldoInicial, cuenta1.getSaldoActual(),
					"El saldo no debe cambiar con depósito negativo");
		}

		@Test
		@DisplayName("Debe rechazar depósito de cero")
		void testDepositarCero() {
			// Arrange
			double montoDeposito = 0.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.depositar(montoDeposito, cuenta1);

			// Assert
			assertFalse(resultado, "El depósito debe retornar false con monto cero");
			assertEquals(saldoInicial, cuenta1.getSaldoActual(),
					"El saldo no debe cambiar con depósito de cero");
		}

		@Test
		@DisplayName("Debe depositar correctamente múltiples montos")
		void testDepositarMultiples() {
			// Arrange
			double deposito1 = 500.0;
			double deposito2 = 300.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			banco.depositar(deposito1, cuenta1);
			banco.depositar(deposito2, cuenta1);

			// Assert
			assertEquals(saldoInicial + deposito1 + deposito2, cuenta1.getSaldoActual(),
					"El saldo debe tener la suma de ambos depósitos");
		}

		@Test
		@DisplayName("Debe depositar correctamente monto decimal")
		void testDepositarMontoDecimal() {
			// Arrange
			double montoDeposito = 250.75;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.depositar(montoDeposito, cuenta1);

			// Assert
			assertTrue(resultado, "El depósito de monto decimal debe ser válido");
			assertEquals(saldoInicial + montoDeposito, cuenta1.getSaldoActual(),
					0.01, "El saldo debe aumentar en el monto depositado");
		}

		@Test
		@DisplayName("Debe depositar grandes montos")
		void testDepositarMontoGrande() {
			// Arrange
			double montoDeposito = 1000000.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.depositar(montoDeposito, cuenta1);

			// Assert
			assertTrue(resultado, "El depósito de monto grande debe ser válido");
			assertEquals(saldoInicial + montoDeposito, cuenta1.getSaldoActual(),
					"El saldo debe aumentar correctamente");
		}
	}

	@Nested
	@DisplayName("Pruebas del método retirar")
	class RetirarTests {

		@Test
		@DisplayName("Debe retirar correctamente un monto válido")
		void testRetirarMontoValido() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double montoRetiro = 300.0;
			double saldoEsperado = 1000.0 - montoRetiro;

			// Act
			boolean resultado = banco.retirar(montoRetiro, cuenta1);

			// Assert
			assertTrue(resultado, "El retiro debe retornar true");
			assertEquals(saldoEsperado, cuenta1.getSaldoActual(),
					"El saldo debe disminuir en el monto retirado");
		}

		@Test
		@DisplayName("Debe rechazar retiro de monto mayor al saldo")
		void testRetirarMontoMayorAlSaldo() {
			// Arrange
			banco.depositar(500.0, cuenta1);
			double montoRetiro = 600.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.retirar(montoRetiro, cuenta1);

			// Assert
			assertFalse(resultado, "El retiro debe retornar false si monto es mayor al saldo");
			assertEquals(saldoInicial, cuenta1.getSaldoActual(),
					"El saldo no debe cambiar si el retiro es rechazado");
		}

		@Test
		@DisplayName("Debe rechazar retiro de monto negativo")
		void testRetirarMontoNegativo() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double montoRetiro = -100.0;
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.retirar(montoRetiro, cuenta1);

			// Assert
			assertFalse(resultado, "El retiro debe retornar false con monto negativo");
			assertEquals(saldoInicial, cuenta1.getSaldoActual(),
					"El saldo no debe cambiar con retiro negativo");
		}

		@Test
		@DisplayName("Debe rechazar retiro de cero")
		void testRetirarCero() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.retirar(0.0, cuenta1);

			// Assert
			assertFalse(resultado, "El retiro debe retornar false con monto cero");
			assertEquals(saldoInicial, cuenta1.getSaldoActual(),
					"El saldo no debe cambiar con retiro de cero");
		}

		@Test
		@DisplayName("Debe retirar el saldo completo")
		void testRetirarSaldoCompleto() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoActual = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.retirar(saldoActual, cuenta1);

			// Assert
			assertTrue(resultado, "Debe permitir retirar el saldo completo");
			assertEquals(0.0, cuenta1.getSaldoActual(),
					"El saldo debe ser cero después de retirar todo");
		}

		@Test
		@DisplayName("Debe retirar correctamente monto decimal")
		void testRetirarMontoDecimal() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double montoRetiro = 250.75;
			double saldoEsperado = 1000.0 - montoRetiro;

			// Act
			boolean resultado = banco.retirar(montoRetiro, cuenta1);

			// Assert
			assertTrue(resultado, "El retiro de monto decimal debe ser válido");
			assertEquals(saldoEsperado, cuenta1.getSaldoActual(),
					0.01, "El saldo debe disminuir en el monto retirado");
		}

		@Test
		@DisplayName("Debe rechazar retiro cuando saldo es cero")
		void testRetirarConSaldoCero() {
			// Arrange
			// No depositar nada, cuenta1 comienza con saldo 0
			double saldoInicial = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.retirar(100.0, cuenta1);

			// Assert
			assertFalse(resultado, "El retiro debe fallar cuando no hay saldo");
			assertEquals(saldoInicial, cuenta1.getSaldoActual(),
					"El saldo debe permanecer en cero");
		}
	}

	@Nested
	@DisplayName("Pruebas del método transferir")
	class TransferirTests {

		@Test
		@DisplayName("Debe transferir correctamente un monto válido")
		void testTransferirMontoValido() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoInicial1 = cuenta1.getSaldoActual();
			double saldoInicial2 = cuenta2.getSaldoActual();
			double montoTransferencia = 300.0;

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, montoTransferencia);

			// Assert
			assertTrue(resultado, "La transferencia debe retornar true");
			assertEquals(saldoInicial1 - montoTransferencia, cuenta1.getSaldoActual(),
					"La cuenta origen debe disminuir en el monto transferido");
			assertEquals(saldoInicial2 + montoTransferencia, cuenta2.getSaldoActual(),
					"La cuenta destino debe aumentar en el monto transferido");
		}

		@Test
		@DisplayName("Debe rechazar transferencia de monto mayor al saldo origen")
		void testTransferirMontoMayorAlSaldo() {
			// Arrange
			banco.depositar(500.0, cuenta1);
			double saldoInicial1 = cuenta1.getSaldoActual();
			double saldoInicial2 = cuenta2.getSaldoActual();
			double montoTransferencia = 600.0;

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, montoTransferencia);

			// Assert
			assertFalse(resultado, "La transferencia debe retornar false si monto es mayor al saldo");
			assertEquals(saldoInicial1, cuenta1.getSaldoActual(),
					"El saldo de origen no debe cambiar");
			assertEquals(saldoInicial2, cuenta2.getSaldoActual(),
					"El saldo de destino no debe cambiar");
		}

		@Test
		@DisplayName("Debe rechazar transferencia de monto negativo")
		void testTransferirMontoNegativo() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoInicial1 = cuenta1.getSaldoActual();
			double saldoInicial2 = cuenta2.getSaldoActual();
			double montoTransferencia = -100.0;

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, montoTransferencia);

			// Assert
			assertFalse(resultado, "La transferencia debe retornar false con monto negativo");
			assertEquals(saldoInicial1, cuenta1.getSaldoActual(),
					"El saldo de origen no debe cambiar");
			assertEquals(saldoInicial2, cuenta2.getSaldoActual(),
					"El saldo de destino no debe cambiar");
		}

		@Test
		@DisplayName("Debe rechazar transferencia de cero")
		void testTransferirCero() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoInicial1 = cuenta1.getSaldoActual();
			double saldoInicial2 = cuenta2.getSaldoActual();

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, 0.0);

			// Assert
			assertFalse(resultado, "La transferencia debe retornar false con monto cero");
			assertEquals(saldoInicial1, cuenta1.getSaldoActual(),
					"El saldo de origen no debe cambiar");
			assertEquals(saldoInicial2, cuenta2.getSaldoActual(),
					"El saldo de destino no debe cambiar");
		}

		@Test
		@DisplayName("Debe transferir todo el saldo")
		void testTransferirSaldoCompleto() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoActual = cuenta1.getSaldoActual();

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, saldoActual);

			// Assert
			assertTrue(resultado, "Debe permitir transferir el saldo completo");
			assertEquals(0.0, cuenta1.getSaldoActual(),
					"El saldo de origen debe ser cero");
			assertEquals(saldoActual, cuenta2.getSaldoActual(),
					"El saldo de destino debe ser igual al saldo origen inicial");
		}

		@Test
		@DisplayName("Debe transferir correctamente monto decimal")
		void testTransferirMontoDecimal() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoInicial1 = cuenta1.getSaldoActual();
			double saldoInicial2 = cuenta2.getSaldoActual();
			double montoTransferencia = 250.75;

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, montoTransferencia);

			// Assert
			assertTrue(resultado, "La transferencia de monto decimal debe ser válida");
			assertEquals(saldoInicial1 - montoTransferencia, cuenta1.getSaldoActual(),
					0.01, "La cuenta origen debe disminuir en el monto transferido");
			assertEquals(saldoInicial2 + montoTransferencia, cuenta2.getSaldoActual(),
					0.01, "La cuenta destino debe aumentar en el monto transferido");
		}

		@Test
		@DisplayName("Debe rechazar transferencia cuando origen no tiene saldo")
		void testTransferirSinSaldoOrigen() {
			// Arrange
			// cuenta1 comienza con saldo 0
			double saldoInicial1 = cuenta1.getSaldoActual();
			double saldoInicial2 = cuenta2.getSaldoActual();

			// Act
			boolean resultado = banco.transferir(cuenta1, cuenta2, 100.0);

			// Assert
			assertFalse(resultado, "La transferencia debe fallar si origen no tiene saldo");
			assertEquals(saldoInicial1, cuenta1.getSaldoActual(),
					"El saldo de origen no debe cambiar");
			assertEquals(saldoInicial2, cuenta2.getSaldoActual(),
					"El saldo de destino no debe cambiar");
		}

		@Test
		@DisplayName("Debe transferir entre múltiples cuentas sin afectar otras")
		void testTransferirMultiples() {
			// Arrange
			Cliente cliente3 = new Cliente("1111111111", "Carlos", "López");
			Cuenta cuenta3 = banco.crearCuenta(cliente3);

			banco.depositar(1000.0, cuenta1);
			banco.depositar(500.0, cuenta3);

			// Act
			banco.transferir(cuenta1, cuenta2, 300.0);
			banco.transferir(cuenta3, cuenta2, 100.0);

			// Assert
			assertEquals(700.0, cuenta1.getSaldoActual(),
					"Cuenta 1 debe tener 700 después de transferir 300");
			assertEquals(400.0, cuenta2.getSaldoActual(),
					"Cuenta 2 debe tener 400 (300 + 100)");
			assertEquals(400.0, cuenta3.getSaldoActual(),
					"Cuenta 3 debe tener 400 después de transferir 100");
		}

		@Test
		@DisplayName("Debe mantener integridad en transferencia fallida")
		void testTransferirIntegridad() {
			// Arrange
			banco.depositar(1000.0, cuenta1);
			double saldoOriginal1 = cuenta1.getSaldoActual();
			double saldoOriginal2 = cuenta2.getSaldoActual();

			// Act - intentar transferir más de lo que tiene
			boolean resultado = banco.transferir(cuenta1, cuenta2, 1500.0);

			// Assert - los saldos no deben cambiar en caso de fallo
			assertFalse(resultado, "La transferencia debe fallar");
			assertEquals(saldoOriginal1, cuenta1.getSaldoActual(),
					"El saldo de origen debe mantenerse intacto");
			assertEquals(saldoOriginal2, cuenta2.getSaldoActual(),
					"El saldo de destino debe mantenerse intacto");
		}
	}

	@Nested
	@DisplayName("Pruebas del método crearCuenta")
	class CrearCuentaTests {

		@Test
		@DisplayName("Debe crear una cuenta con código único")
		void testCrearCuentaCodigoUnico() {
			// Arrange
			Cliente cliente = new Cliente("9999999999", "Pedro", "Ruiz");
			int codigoAnterior = banco.getUltimoCodigo();

			// Act
			Cuenta nuevaCuenta = banco.crearCuenta(cliente);

			// Assert
			assertNotNull(nuevaCuenta, "La cuenta no debe ser nula");
			assertEquals("1002", nuevaCuenta.getId(), "El código debe ser secuencial");
			assertEquals(codigoAnterior + 1, banco.getUltimoCodigo(),
					"El código debe incrementarse");
		}

		@Test
		@DisplayName("Debe asignar propietario a la nueva cuenta")
		void testCrearCuentaAsignaPropietario() {
			// Arrange
			Cliente cliente = new Cliente("8888888888", "Ana", "Martínez");

			// Act
			Cuenta nuevaCuenta = banco.crearCuenta(cliente);

			// Assert
			assertNotNull(nuevaCuenta.getPropietario(), "El propietario no debe ser nulo");
			assertEquals("8888888888", nuevaCuenta.getPropietario().getCedula(),
					"El propietario debe ser el cliente especificado");
		}

		@Test
		@DisplayName("Debe inicializar saldo en cero")
		void testCrearCuentaSaldoCero() {
			// Arrange
			Cliente cliente = new Cliente("7777777777", "Roberto", "Sánchez");

			// Act
			Cuenta nuevaCuenta = banco.crearCuenta(cliente);

			// Assert
			assertEquals(0.0, nuevaCuenta.getSaldoActual(),
					"El saldo inicial debe ser cero");
		}

		@Test
		@DisplayName("Debe asignar tipo 'A' por defecto")
		void testCrearCuentaTipo() {
			// Arrange
			Cliente cliente = new Cliente("6666666666", "Laura", "Fernández");

			// Act
			Cuenta nuevaCuenta = banco.crearCuenta(cliente);

			// Assert
			assertEquals("A", nuevaCuenta.getTipo(),
					"El tipo de cuenta debe ser 'A'");
		}
	}
}