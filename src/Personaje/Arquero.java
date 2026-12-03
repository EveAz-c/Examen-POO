package Personaje;

public class Arquero extends Personaje{
    private double punteria;
    private int flechas;
    private int dano;

    public Arquero(double punteria, int flechas){
        super(nombre,vidaActual, vidaMaxima, nivel);
        this.punteria = punteria;
        this.flechas = flechas;
        this.dano = dano;
        this.nombre = nombre;

    }
    public double getPunteria(){
        return punteria;
    }
    public int getFlechas(){
        return flechas;
    }
    public int getDano(){
        return dano;
    }

    public void setPunteria(){
        this.punteria = punteria;
    }

    public void setFlechas(){
        this.flechas = flechas;
    }

    public void setDano(){
        this.dano = dano;
    }
    @Override 
    public void recibirDano(int vidaActual){
        
    }


    @Override 
    public void calcularAtaque(){
        if(punteria -= 0){
            System.out.println("¡Casi, estuviste cerca");
        }
        else if (punteria -= 30){
            System.out.println("¡Que buena punteria, sigue así");
        } 
        else if (punteria -= 60){
            System.out.println("¡Excelente, que buen tiro");
        }
        else (punteria += 90){
            System.out.println("¡Fascinante!");
        }
        return 0;
    };




}