public class SoldadoRaso implements Enemigo {
    private int salud;
    private int danoAtaque;
    private double velocidad;
    private String comportamiento;
    public SoldadoRaso(){
        //Asignación automática de atributos y comportamiento táctico inicial
        this.salud = 100;
        this.danoAtaque = 15;
        this.velocidad = 4.5;
        this.comportamiento = "Patrullaje terrestre y búsqueda de cobertura";
    }
    @Override
    public void mostrarEstado(){
        System.out.println("Soldado Raso -> Salud: " +salud+ " | Daño: " +danoAtaque+ " | Velocidad: " +velocidad+ " | Táctica: " +comportamiento);
    }
}