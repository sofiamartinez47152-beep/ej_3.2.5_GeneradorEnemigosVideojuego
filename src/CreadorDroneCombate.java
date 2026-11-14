public class CreadorDroneCombate extends CreadorEnemigo {
    @Override
    public Enemigo crearEnemigo(){
        return new DroneCombate(); //Fábrica especializada en crear Drones de Combate
    }
}