import io.reactivex.Observable;

/**
 * OPERADOR: map
 * 
 * ¿Qué hace? Transforma cada elemento del flujo aplicando una función.
 * 
 * Analogía: Tienes manzanas 🍎 y las conviertes en jugo 🧃
 * Cada número entra → se multiplica por 2 → sale el resultado.
 */
public class MapOperatorExample {
    public static void main(String[] args) {

        System.out.println("=== Operador MAP ===");
        System.out.println("Entrada: 1, 2, 3, 4, 5");
        System.out.println("Operación: multiplicar cada número por 2");
        System.out.println("Salida:");

        Observable.just(1, 2, 3, 4, 5)        // Crea un flujo con los números 1 al 5
                .map(item -> item * 2)          // Transforma cada número: lo multiplica por 2
                .subscribe(System.out::println); // Se suscribe y muestra cada resultado

        // Salida esperada: 2, 4, 6, 8, 10
    }
}
