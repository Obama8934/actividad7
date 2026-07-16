package actividad7;

public class Libro {

    private String titulo;
    private String autor;
    private int stock;

    public Libro(String titulo, String autor, int stock) {
        this.titulo = titulo;
        this.autor = autor;
        this.stock = stock;
    }
    
    public Libro(Libro otro) {
        this.titulo = otro.titulo;
        this.autor = otro.autor;
        this.stock = otro.stock;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void prestar() {
        if (stock > 0) {
            stock--;
            System.out.println("Préstamo realizado.");
        } else {
            System.out.println("No hay stock disponible.");
        }
    }

    public void devolver() {
        stock++;
        System.out.println("Libro devuelto.");
    }

    @Override
	public String toString() {
		return "Libro [titulo=" + titulo + ", autor=" + autor + ", stock=" + stock + "]";
	}
}
