package personaje;

public class Dragon extends Personaje {
    private int fuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int fuego) {
        super(nombre, vidaMaxima, nivel);
        this.fuego = fuego;
    }

    public int getFuego() { return fuego; }
    public void setFuego(int fuego) { this.fuego = fuego; }

    @Override
    public int calcularAtaque() {
        return fuego + nivel;
    }
}
