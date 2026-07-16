package actividad7;

public final class AudioLibro extends Libro {

    private int duracion;
    private String narrador;

    public AudioLibro(String titulo, String autor, int stock, int duracion, String narrador) {
        super(titulo, autor, stock);
        this.duracion = duracion;
        this.narrador = narrador;
    }

    // Constructor copia
    public AudioLibro(AudioLibro otro) {
        super(otro);
        this.duracion = otro.duracion;
        this.narrador = otro.narrador;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }

    @Override
	public String toString() {
		return "AudioLibro:" + super.toString() + " duracion:" + duracion + "  narrador:" + narrador;
				}
}
