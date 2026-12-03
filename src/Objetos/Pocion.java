package objetos;

import personaje.Personaje;

public class Pocion {
    private String nombre;
    private int curacion;

    public Pocion(String nombre, int curacion) {
        this.nombre = nombre;
        this.curacion = curacion;
    }

    public String getNombre() { return nombre; }
    public int getCuracion() { return curacion; }

    public void usar(Personaje p) {
        System.out.println(p.getNombre() + " usa " + nombre);
        p.curar(curacion);
    }
}
