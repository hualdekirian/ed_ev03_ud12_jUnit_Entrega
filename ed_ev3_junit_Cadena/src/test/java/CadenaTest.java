import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CadenaTest {
	Cadena prueba;

	@BeforeEach
	void setUp() throws Exception {
		prueba = new Cadena();
	}

	@Test
	void testLongitudFail() {
		int expected = 5;
		int actual = prueba.longitud("hola");
		assertEquals(expected, actual);
	}
	
	@Test
	void testLongitud() {
		int expected = 4;
		int actual = prueba.longitud("hola");
		assertEquals(expected, actual);
	}
	
	@Test
	void testVocalesFail() {
		int expected = 3;
		int actual = prueba.vocales("hola");
		assertEquals(expected, actual);
	}
	
	@Test
	void testVocales() {
		int expected = 2;
		int actual = prueba.vocales("hola");
		assertEquals(expected, actual);
	}
	
	@Test
	void testInvertirFail() {
		String expected = "hola";
		String actual = prueba.invertir("hola");
		assertEquals(expected, actual);
	}
	
	@Test
	void testInvertir() {
		String expected = "aloh";
		String actual = prueba.invertir("hola");
		assertEquals(expected, actual);
	}
	
	@Test
	void testContarLetraFail() {
		int expected = 2;
		int actual = prueba.contarLetra("hola", 'a');
		assertEquals(expected, actual);
	}
	
	@Test
	void testContarLetra() {
		int expected = 1;
		int actual = prueba.contarLetra("hola", 'a');
		assertEquals(expected, actual);
	}
	
	

}
