package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductoTest {
	Producto producto;

	@BeforeEach
	void setUp() throws Exception {
		producto = new Producto("pan", 0.50f, 1);
	}

	@Test
	void testNuevo() {
		assertEquals("pan", producto.getNombre());
		assertEquals(0.50f, producto.getPrecio());
		assertEquals(1, producto.getCantidad());
	}
	
	@Test
	void testPrecioTotal() {
		float expected = 0.50f;
		float actual = producto.precioTotal();
		assertEquals(expected, actual);
	}

}