package tds.biblioteca.modelo;

import java.util.ArrayList;
import java.util.List;

public class Autor {
	private long id;
	private String nombre;
	private List<Libro> librosEscritos;

	/** Autor todavía no persistido: el id lo asigna la base de datos. */
	public Autor(String nombre) {
		this.nombre = nombre;
		this.librosEscritos = new ArrayList<Libro>();
	}

	public Autor(long id, String nombre) {
		this.id = id;
		this.nombre = nombre;
	}

	
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void addLibro(Libro l) {
		librosEscritos.add(l);
	}
	
	public List<Libro> getListaLibros(){
		return this.librosEscritos;
	}
	
	
	@Override
	public String toString() {
		return "Autor [id=" + id + ", nombre=" + nombre + "]";
	}
}
