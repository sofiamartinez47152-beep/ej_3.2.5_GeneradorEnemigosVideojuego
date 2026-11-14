public class Main {
    public static void main(String[] args){
        System.out.println("\nRonda 1: Desplegando Soldado Raso...");
        CreadorEnemigo spawnerSoldado = new CreadorSoldadoRaso();
        spawnerSoldado.desplegarEnemigo();

        System.out.println("\nRonda 2: Desplegando Drone de Combate...");
        CreadorEnemigo spawnerDrone = new CreadorDroneCombate();
        spawnerDrone.desplegarEnemigo();
    }
}