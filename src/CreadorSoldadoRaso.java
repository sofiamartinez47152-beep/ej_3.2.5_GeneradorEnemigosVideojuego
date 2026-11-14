public class CreadorSoldadoRaso extends CreadorEnemigo {
    @Override
    public Enemigo crearEnemigo(){
        return new SoldadoRaso(); //Fábrica especializada en crear Soldados Rasos
    }
}