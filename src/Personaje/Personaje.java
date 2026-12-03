package Personaje;

public abstract class Personaje{
    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected String nivel;
    
    public Personaje(String nombre, int vidaActual, int vidaMaxima, String nivel){
        this.nombre = nombre;
        this.vidaActual = vidaActual;
        this.vidaMaxima = vidaMaxima;
        this.nivel = nivel;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setVidaActual(int vidaActual){
        this.vidaActual = vidaActual;
    }

    public void setVidaMaxima(int vidaMaxima){
        this.vidaMaxima = vidaMaxima;
    }    

    public void setNivel(String nivel){
        this.nivel = nivel;
    }

    
    public String getNombre(){
        return nombre;
    }
    public int getvidaActual(){
        return vidaActual;
    }
    public int getvidaMaxima(){
        return vidaMaxima;
    }
    public String getNivel(){
        return nivel;
    }

    public void recibirDano(int vidaActual){
        vidaActual -= ;
        
    }

    public boolean estaVivo(){
        if(vidaActual == 0){
            System.out.println("Esta muerto");
        return true;
        }
        else {
            return false;
        }
    }
    
    public abstract void calcularAtaque();




}