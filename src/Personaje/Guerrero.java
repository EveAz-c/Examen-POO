package Personaje;

public class Arquero extends Personaje{
    private int fuerza;

    public Arquero(double punteria, int flechas){
        super(nombre,vidaActual, vidaMaxima, nivel);
        this.fuerza = fuerza;
    }
    public double getFuerza(){
        return fuerza;
    }


    public void setFuerza(){
        this.fuerza = fuerza;
    }

    @Override 
    public void recibirDano(int vidaActual){
        
    }


    @Override 
    public void calcularAtaque(){
        if(fuerza -= 0){
            System.out.println("¡Casi, estuviste cerca");
        }
        else if (fuerza  -= 30){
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