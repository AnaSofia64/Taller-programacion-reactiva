import io.reactivex.Observable;

/**
 * OPERADOR: merge
 * 
 * ¿Qué hace? Combina dos o más Observables en uno solo, emitiendo
 * los elementos en el orden en que llegan.
 * 
 * Analogía: Dos ríos 🌊🌊 que se unen en uno solo 🌊
 * Los elementos de ambos flujos se mezclan en uno.
 */
public class MergeOperatorExample {
    public static void main(String[] args) {

        System.out.println("=== Operador MERGE ===");
        System.out.println("Flujo 1: 1, 3, 5  (impares)");
        System.out.println("Flujo 2: 2, 4, 6  (pares)");
        System.out.println("Salida combinada:");

        Observable<Integer> observable1 = Observable.just(1, 3, 5); // Flujo con números impares
        Observable<Integer> observable2 = Observable.just(2, 4, 6); // Flujo con números pares

        Observable.merge(observable1, observable2)  // Une los dos flujos en uno
                .subscribe(System.out::println);     // Muestra todos los elementos

        // Salida esperada: 1, 3, 5, 2, 4, 6
    }
}
