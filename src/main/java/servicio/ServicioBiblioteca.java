package servicio;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import tds.biblioteca.modelo.Autor;
import tds.biblioteca.modelo.Libro;

public class ServicioBiblioteca {

	public List<String> getTitulosOrdenadosDelAutor(List<Libro> listaLibros, Autor autor){
		return listaLibros.stream()
				.filter(l -> l.getAutor().equals(autor))
				.map(l -> l.getTitulo())
				.sorted()
				.collect(Collectors.toList());
	}
	
	public boolean contienePalabra(List<Libro> listaLibros, String palabra) {
		return listaLibros.stream()
				.anyMatch(l -> l.getTitulo().toLowerCase().contains(palabra.toLowerCase()));
	}
	
/*	
//	Transformar Libro en String (.map(...)): Como te piden los títulos y no los objetos Libro enteros, 
//	extraes el título de cada libro que pasó el filtro:
//		.map(Libro::getTitulo) (o libro -> libro.getTitulo())
*/	
	
	public Map<String, List<Libro>> juntarAutoresLibros(List<Libro> listaLibros){
		return listaLibros.stream()
				.collect(Collectors.groupingBy(l -> l.getAutor().getNombre())); //Como no tiene autor.equals ...
	}

	
/*
 * Ordenar y guardar (.sorted() + .collect(...)): Como el flujo ahora lleva String (que ya tienen orden 
 * alfabético natural), .sorted() sin parámetros los ordena de la A a la Z, y .collect(Collectors.toList()) 
 * los empaqueta en una lista.
 */
	public Optional<String> autorConMasLibros(List<Libro> listaLibros){
		return juntarAutoresLibros(listaLibros).entrySet().stream() //entrySet() va cogiendo entrada por entrada de un mapa
				.max(Comparator.comparingInt(entry -> entry.getValue().size()))
				.map(Map.Entry::getKey);
		
	}
	
	public double getMediaPaginasAutor(List<Libro> listaLibros, String nombreAutor) {
		return listaLibros.stream()
				.filter(l -> l.getAutor().getNombre().equals(nombreAutor))
				.mapToInt(l -> l.getPaginas())
				.average().orElse(0.0);
		
	}
	
	public List<String> getTitulosMasLargos(List<Libro> listaLibros, int n){
		return listaLibros.stream()
				.sorted(Comparator.comparingInt(Libro::getPaginas).reversed())
				.limit(n)
				.map(Libro::getTitulo)
				.collect(Collectors.toList());
	}
	
	public List<String> getAutoresConLibrosLargos(List<Libro> listaLibros, int minPaginas){
		return listaLibros.stream()
				.filter(l -> l.getPaginas() > minPaginas)
				.map(l -> l.getAutor().getNombre()) 
				.collect(Collectors.toList());
	}
	
	public long contarTotalLibros(List<Autor> autores) {
		return autores.stream()
				.mapToInt(a -> a.getListaLibros().size())
				.sum();
	}
	//Clasifica los libros de la lista en una tabla que asocia true con aquellos libros cuyo 
//	número de páginas supera umbralPaginas, y false con el resto.
	public Map<Boolean, List<Libro>> separarPorLongitud(List<Libro> listaLibros, int umbralPaginas){
		return listaLibros.stream()
				.collect(Collectors.partitioningBy(l -> l.getPaginas() > umbralPaginas));
	}
	
//	Retorna un mapa que asocia el nombre de cada autor con la media de páginas de todos sus libros.
	public Map<String, Double> getMediaPaginasPorAutor(List<Libro> listaLibros){
		return listaLibros.stream()
				.collect(Collectors.groupingBy(
						l->l.getAutor().getNombre(), 
						Collectors.averagingInt(Libro::getPaginas)
						));
	}
	
	public boolean existeLibroDeAutor(List<Libro> listaLibros, String nombreAutor) {
		return listaLibros.stream()
				.anyMatch(l -> l.getAutor().getNombre().equals(nombreAutor));
	}

	public List<String> getTitulosOrdenadosPorAutorYTitulo(List<Libro> listaLibros){
		return listaLibros.stream()
				.sorted(Comparator.comparing((Libro l) -> l.getAutor().getNombre())
				.thenComparing(Libro::getTitulo))
				.map(Libro::getTitulo)
				.collect(Collectors.toList());				
	}		
	
	/*public Map<String, Long> contarLibrosPorAutor(List<Libro> listaLibros){
		return listaLibros.stream()
				.map(l -> l.getAutor().getNombre())
				.
	}
	
	public Optional<Libro> getLibroMasCortoDeAutor(List<Libro> listaLibros, String nombreAutor){
		
	}*/
	
	
}
