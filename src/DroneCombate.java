public class DroneCombate implements Enemigo {
    private int salud;
    private int danoAtaque;
    private double velocidad;
    private String comportamiento;
    public DroneCombate(){
        //Asignación automática de atributos y comportamiento táctico inicial para el drone
        this.salud = 50;
        this.danoAtaque = 25;
        this.velocidad = 8.0;
        this.comportamiento = "Vuelo evasivo y ataque aéreo directo";
    }
    @Override
    public void mostrarEstado(){
        System.out.println("Drone de Combate -> Salud: " +salud+ " | Daño: " +danoAtaque+ " | Velocidad: " +velocidad+ " | Táctica: " +comportamiento);
    }
}