package es.upm.recursividad;

public class InvertirCadena {
	
	public static String invertir(String texto) {
		//Codigo general
		//Caso base
		if(texto.length() == 1) {
			return texto;
		}
		//Paso recursivo
		return texto.charAt(texto.length()-1) + invertir(texto.substring(0, texto.length()-1));
		
	}
	
	public static void main(String[] args) {
		
		System.out.println(invertir("Hola, mi nombre es David"));
	}

}
