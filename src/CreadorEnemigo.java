public abstract class CreadorEnemigo {
    public abstract Enemigo crearEnemigo(); //Metodo fábrica: Las subclases deciden qué enemigo instancia
    //Lógica de negocio central que gestiona el despliegue en el mapa
    public void desplegarEnemigo(){
        System.out.println("Calculando coordenadas de spawn y dificultad del nivel...");
        Enemigo enemigo = crearEnemigo(); //Pide el objeto a la fábrica correspondiente
        enemigo.mostrarEstado(); //Muestra la configuración y comportamiento asignado
    }
}