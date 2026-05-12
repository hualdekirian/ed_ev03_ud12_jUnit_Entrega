package org.cuatrovientos.ed;

import java.util.Random;

public class GeneradorIp {
	public int generarNumero(int min, int max) {
		int numero = 0;
		Random rnd = new Random();
		numero = rnd.nextInt(min, max + 1);
		return numero;
	}
	
	public String generarIp() {
		int primerOcteto = 0;
		int segundoOcteto = 0;
		int tercerOcteto = 0;
		int cuartoOcteto = 0;
		primerOcteto = generarNumero(1, 254);
		segundoOcteto = generarNumero(0, 255);
		tercerOcteto = generarNumero(0, 255);
		cuartoOcteto = generarNumero(1, 254);
		String ipEntera = "";
		ipEntera = primerOcteto + "." + segundoOcteto + "." + tercerOcteto + "." + cuartoOcteto;
		return ipEntera;
	}
}
