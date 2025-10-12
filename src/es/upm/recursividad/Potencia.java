package es.upm.recursividad;

public class Potencia {
	

	
	public static double potencia(double base, double exponente) {
		//Código general
		//Caso base
		if(exponente == 0) {
			return 1;
		}
		//Paso recursivo
		if(exponente > 0) {
			return base*potencia(base , exponente-1);
		}
		if(exponente < 0) {
			return 1/potencia(base, -exponente);
		}
		
		return -1;
	}
	
	public static void main (String[] args) {
		
		System.out.println(potencia(2,0));
	}

}
