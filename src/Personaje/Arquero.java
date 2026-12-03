package personaje;

public class Arquero extends Personaje {
    private int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel);
        this.punteria = punteria;
        this.flechas = flechas;
    }

    public int getPunteria() { return punteria; }
    public int getFlechas() { return flechas; }
    public void setPunteria(int punteria) { this.punteria = punteria; }
    public void setFlechas(int flechas) { this.flechas = flechas; }

    @Override
    public int calcularAtaque() {
        if (flechas > 0) {
            flechas--;
            return punteria + nivel;
        }
        System.out.println(nombre + " no tiene flechas");
        return 0;
    }
}
