import io.reactivex.Observable;

/**
 * OPERADOR: flatMap
 * 
 * ¿Qué hace? Transforma cada elemento en un nuevo Observable y los aplana en uno solo.
 * 
 * Analogía: Cada caja tiene varias pelotas. flatMap abre todas las cajas
 * y pone todas las pelotas en una sola fila.
 * 
 * Ejemplo: El número 1 genera [10, 20], el 2 genera [20, 40], el 3 genera [30, 60]
 * Todo queda en un solo flujo: 10, 20, 20, 40, 30, 60
 */
public class FlatMapOperatorExample {
    public static void main(String[] args) {

        System.out.println("=== Operador FLATMAP ===");
        System.out.println("Entrada: 1, 2, 3");
        System.out.println("Operación: cada número genera dos valores (x10 y x20)");
        System.out.println("Salida:");

        Observable.just(1, 2, 3)                                    // Flujo con 1, 2, 3
                .flatMap(item -> Observable.just(item * 10, item * 20)) // Cada número genera 2 nuevos
                .subscribe(System.out::println);                        // Muestra todos en un solo flujo

        // Salida esperada: 10, 20, 20, 40, 30, 60
    }
}
