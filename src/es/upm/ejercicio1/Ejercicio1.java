package es.upm.ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	//Mover N discos de la torre A a la torre B (tenemos una torre intermedia)
	//1. Los discos se mueven de forma individual
	//2. No puede haber un disco mas ancho sobre otro menos estrecho
	//3.  Solo podemos mover el disco que se encuentra en la parte mas alta de la torre
	//Podemos representar las tres torres con un array de dos dimensiones, representadno la primera dimension cada una de las torres y la segunda los elementos en cada una de ellas
	
	public class Hanoi {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n;
	        System.out.println("Numero de discos: ");
	        n = sc.nextInt();
	        Hanoi(n,1,2,3);  //1:origen  2:auxiliar 3:destino
	        System.out.println("Realizado en " + movimientos + " movimientos");
	    }

	    public static int movimientos = 0;
	    //Método Torres de Hanoi Recursivo
	    public static void Hanoi(int n, int origen,  int auxiliar, int destino){
	    	if(n==1){
	           System.out.println("mover disco de " + origen + " a " + destino);
	           movimientos ++;
	        }else{
	           Hanoi(n-1, origen, destino, auxiliar);
	           System.out.println("mover disco de "+ origen + " a " + destino);
	           movimientos++;
	           Hanoi(n-1, auxiliar, origen, destino);
	        }
	    }
	}
}
