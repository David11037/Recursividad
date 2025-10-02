package recursion.data;

import java.util.*;

public class Persona {

	private String nombre;
	private List<Persona> hijos;
	
	public Persona(String nombre) {
		super();
		this.nombre = nombre;
		this.hijos = new ArrayList<Persona>();
	}
	
	
	
	
	public String getNombre() {
		return nombre;
	}



	public List<Persona> getHijos() {
		return hijos;
	}
	
	public void addHijo(Persona p) {
		if(!hijos.contains(p))
			hijos.add(p);
	}
	
	public String descendientes() {
		
		//Caso base
		if(this.hijos.size() == 0) {
			return this.nombre;
		}
		
		//Paso recursivo
		String misDescendientes = this.nombre + ": ";
		for(Persona hijo: this.hijos) {
			String descendientes = hijo.descendientes();
			misDescendientes = misDescendientes + descendientes + ", ";
		}
		return misDescendientes;
	}


	public static void main(String[] args) {
		
		Persona ro = new Persona("Rodrigo");
		Persona no = new Persona("Nora");
		ro.addHijo(no);
		Persona afro = new Persona("Afrodita");
		ro.addHijo(afro);
		Persona lu = new Persona("Lucia");
		no.addHijo(lu);
		Persona ra = new Persona("Ramona");
		no.addHijo(ra);
		Persona per = new Persona("Perseo");
		afro.addHijo(per);
		Persona cro = new Persona("Cronos");
		afro.addHijo(cro);
		System.out.println(ro.descendientes());
	}

}
