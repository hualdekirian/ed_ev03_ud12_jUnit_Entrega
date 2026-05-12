public class Cadena {
	
	public int longitud(String cadena) {
		int longitudCadena = cadena.length();
		
		return longitudCadena;
	}
	
	public int vocales(String cadena) {
		String vocales = "aeiou";
		int numVeces = 0;
		
		for (int i = 0; i < cadena.length(); i++) {
			char letraActual = cadena.charAt(i);
			if (vocales.contains(String.valueOf(letraActual))) {
				numVeces += 1;
			}
		}
		
		return numVeces;
	}
	
	public String invertir(String cadena) {
		String cadenaInverso = "";
		
		for (int i = cadena.length() - 1; i >= 0; i--) {
			cadenaInverso += cadena.charAt(i);
		}
		
		return cadenaInverso;
	}
	
	public int contarLetra(String cadena, char caracter) {
		int numVeces = 0;

		char[] listaCadena = cadena.toCharArray();
		
		for (int i = 0; i < listaCadena.length; i++) {
			if (listaCadena[i] == caracter) {
				numVeces += 1;
			}
		}
		
		return numVeces;
	}
	
}