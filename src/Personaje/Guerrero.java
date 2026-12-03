package personaje;

public class Guerrero extends Personaje {
    private int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int fuerza) {
        super(nombre, vidaMaxima, nivel);
        this.fuerza = fuerza;
    }

    public int getFuerza() { return fuerza; }
    public void setFuerza(int fuerza) { this.fuerza = fuerza; }

    @Override
    public int calcularAtaque() {
        return fuerza + nivel;
    }
}
