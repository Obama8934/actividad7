package actividad7;

public class Manga extends Libro {

    private int numeroTomo;
    private String ilustrador;

    public Manga(String titulo, String autor, int stock, int numeroTomo, String ilustrador) {
        super(titulo, autor, stock);
        this.numeroTomo = numeroTomo;
        this.ilustrador = ilustrador;
    }

    public Manga(Manga otro) {
        super(otro);
        this.numeroTomo = otro.numeroTomo;
        this.ilustrador = otro.ilustrador;
    }

    public int getNumeroTomo() {
        return numeroTomo;
    }

    public void setNumeroTomo(int numeroTomo) {
        this.numeroTomo = numeroTomo;
    }

    public String getIlustrador() {
        return ilustrador;
    }

    public void setIlustrador(String ilustrador) {
        this.ilustrador = ilustrador;
    }

    @Override
    public String toString() {
        return "Manga:" + super.toString() + " Tomo: " + numeroTomo + " Ilustrador: " + ilustrador;
    }
}
