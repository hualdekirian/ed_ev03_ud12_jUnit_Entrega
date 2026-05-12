
package ed_ev3_junit_DireccionesIp;
import org.cuatrovientos.ed.GeneradorIp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GeneradorIpTest {
	GeneradorIp generador;

	@BeforeEach
	void setUp() throws Exception {
		generador = new GeneradorIp();
	}

	@Test
	void testGenerarNumero() {
		for (int i = 0; i < 1000; i++) {
			int numero = generador.generarNumero(0, 254);
			assertTrue(numero >= 0 && numero <= 254);
		}
	}
	
	@Test
	void testGeneraIp() {
		String ip = generador.generarIp();
		assertFalse(ip.startsWith("0"));
		assertFalse(ip.endsWith(".0"));
	}

}