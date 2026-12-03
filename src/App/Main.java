package app;
import personaje.*;
import objetos.*;

public class Main {
    public static void main(String[] args) {
        Arquero arquero = new Arquero("Legolas", 80, 3, 10, 5);
        Guerrero guerrero = new Guerrero("Conan", 120, 2, 15);
        Mago mago = new Mago("Merlin", 70, 4, 12);
        Orco orco = new Orco("Grog", 100, 2, 14);
        Dragon dragon = new Dragon("Smaug", 200, 5, 25);

        Arma espada = new Arma("Espada", 5);
        Pocion pocion = new Pocion("Pocion de vida", 30);

        System.out.println("--- Combate ---");
        dragon.recibirDano(arquero.calcularAtaque());
        dragon.recibirDano(guerrero.calcularAtaque() + espada.getDanoExtra());
        dragon.recibirDano(mago.calcularAtaque());
        orco.recibirDano(dragon.calcularAtaque());

        guerrero.recibirDano(dragon.calcularAtaque());
        pocion.usar(guerrero);

        System.out.println("El dragon esta vivo? " + dragon.estaVivo());
    }
}
