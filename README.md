# Ejercicio 3.2.5 - Generador de Enemigos para Videojuego de Acción
## Contexto del Problema
- Un videojuego de disparos en primera persona genera dinámicamente diferentes tipos de enemigos (como Soldados Rasos y Drones de Combate) en función del nivel de dificultad seleccionado por el jugador, cada uno con atributos de resistencia y velocidad propios.
## Objetivo
- Controlar la creación de jerarquías de objetos complejos con configuraciones iniciales diferenciadas mediante factorías especializadas.
### Requisitos funcionales:
* Instanciar enemigos con atributos de salud, daño de ataque y velocidad específicos según el tipo seleccionado.
* Proveer un método de fábrica que construya el enemigo y le asigne automáticamente su comportamiento táctico inicial.
### Restricciones técnicas:
* La lógica de asignación de atributos iniciales debe residir dentro de las subclases creadoras o de los productos concretos, evitando bloques condicionales en el cliente.
* El código cliente debe solicitar la creación del enemigo únicamente indicando el tipo deseado a la estructura creadora.
# Salida por Consola
<img width="1017" height="343" alt="image" src="https://github.com/user-attachments/assets/eaaf1fd4-cdf4-4c87-bcf5-f02100107f85" />
