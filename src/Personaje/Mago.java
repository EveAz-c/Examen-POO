package personaje;

public class Mago extends Personaje {
    private int poder;

    public Mago(String nombre, int vidaMaxima, int nivel, int poder) {
        super(nombre, vidaMaxima, nivel);
        this.poder = poder;
    }

    public int getPoder() { return poder; }
    public void setPoder(int poder) { this.poder = poder; }

    @Override
    public int calcularAtaque() {
        return poder + nivel * 2;
    }
}
