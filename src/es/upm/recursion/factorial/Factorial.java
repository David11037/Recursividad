package es.upm.recursion.factorial;

import java.io.IOException;
import java.util.Scanner;

public class Factorial {
	
	public static long getFactorial(long n) throws IOException{
		//Código general
		if (n < 0) {
			throw new IOException();
		}
		
		if (n == 0) {
			return 1;
		}
		
		//Caso base
		if (n == 1) {
			return n;
		}
		
		//Paso recursivo
		long factorial = n * getFactorial(n-1);
		
		return factorial;
	}
	
	public static void ex232(int n) {
		 if (n <= 0) return;
		 System.out.println(n);
		 ex232(n-2);
		 ex232(n-3);
		 System.out.println(n);
		}
	
	public static String ex233(int n) {
		 if (n <= 0) return "";
		 return ex233(n-3) + n + ex233(n-2) + n;
		}
	
	public static String ex234(int n) {
		 String s = ex234(n-3) + n + ex234(n-2) + n;
		 if (n <= 0) return "";
		 return s;
		}
	
	public static int misterio(int a, int b) {
		 if (b == 0) return 0;
		 if (b % 2 == 0) return misterio(a*a, b/2);
		 return misterio(a*a, b/2) + a;
		}
	
	public static void main(String[] args) {
		
		System.out.println(misterio(2,25));
		
		// Nos dan un número, hay que multiplicar todos los términos desde el 1 hasta ese número
		Scanner sc = new Scanner (System.in);
		System.out.println("Intoduzca un número: ");
		long value = sc.nextInt();
		
		try {
		System.out.println("El factorial de " + value + "  es: " + getFactorial(value));
		}catch (IOException e) {
			System.out.println("El valor no puede ser negativo");
		}
		
	}

}
