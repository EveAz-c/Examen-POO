package personaje;

public abstract class Personaje {
    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Personaje(String nombre, int vidaMaxima, int nivel) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public String getNombre() { return nombre; }
    public int getVidaActual() { return vidaActual; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getNivel() { return nivel; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setVidaActual(int vidaActual) { this.vidaActual = vidaActual; }
    public void setVidaMaxima(int vidaMaxima) { this.vidaMaxima = vidaMaxima; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public void recibirDano(int dano) {
        vidaActual = vidaActual - dano;
        if (vidaActual < 0) {
            vidaActual = 0;
        }
        System.out.println(nombre + " recibe " + dano + " de dano. Vida: " + vidaActual + "/" + vidaMaxima);
    }

    public void curar(int cantidad) {
        vidaActual = vidaActual + cantidad;
        if (vidaActual > vidaMaxima) {
            vidaActual = vidaMaxima;
        }
        System.out.println(nombre + " se cura " + cantidad + ". Vida: " + vidaActual + "/" + vidaMaxima);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public abstract int calcularAtaque();
}
