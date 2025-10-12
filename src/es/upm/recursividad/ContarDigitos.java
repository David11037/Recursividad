package es.upm.recursividad;

public class ContarDigitos {
	
	public static int digitos = 0;
	
	public static int contarDigitos (int n) {
		//Codigo general
		//Caso base
		if (n/10 == 0) {
			return 1;
		}
		digitos = 1 + contarDigitos(n/10);
		//Paso recursivo
		return digitos;
	}
	
	public static void main (String[] args) {
		
		System.out.println(contarDigitos(1236576833));
	}

}
