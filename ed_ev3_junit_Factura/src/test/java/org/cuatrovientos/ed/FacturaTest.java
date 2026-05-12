package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacturaTest {
	Factura factura;

	@BeforeEach
	void setUp() throws Exception {
		factura = new Factura();
		factura.meterProducto(new Producto("pan", 0.50f, 2));
		factura.meterProducto(new Producto("leche", 1.00f, 1));
	}

	@Test
	void testTotalFactura() {
		float expected = 2.00f;
		float actual = factura.totalFactura();
		assertEquals(expected, actual);
	}
	
	@Test
	void testAplicarIva() {
		float iva = 21f;
		float expected = 2.42f;
		float actual = factura.aplicarIva(iva);
		assertEquals(expected, actual, 0.01f);
	}

}