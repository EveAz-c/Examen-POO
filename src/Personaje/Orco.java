package personaje;

public class Orco extends Personaje {
    private int furia;

    public Orco(String nombre, int vidaMaxima, int nivel, int furia) {
        super(nombre, vidaMaxima, nivel);
        this.furia = furia;
    }

    public int getFuria() { return furia; }
    public void setFuria(int furia) { this.furia = furia; }

    @Override
    public int calcularAtaque() {
        return furia + nivel;
    }
}
