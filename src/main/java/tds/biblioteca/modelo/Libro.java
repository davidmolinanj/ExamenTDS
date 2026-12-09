package tds.biblioteca.modelo;

public class Libro {
	private long id;
	private String titulo;
	private Autor autor;
	private int paginas;

	/** Libro todavía no persistido: el id lo asigna la base de datos. */
	public Libro(String titulo, Autor autor, int paginas) {
		this.titulo = titulo;
		this.autor = autor;
		this.paginas = paginas;
	}

	public Libro(long id, String titulo, Autor autor) {
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
	}
	
	public Libro(String titulo, Autor autor) {
		this(titulo, autor, 40);
	}
	
	
	public int getPaginas() {
		return paginas;
	}
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public Autor getAutor() {
		return autor;
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", titulo=" + titulo + ", autor=" + autor.getNombre() + "]";
	}
}
