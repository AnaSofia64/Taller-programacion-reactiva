import io.reactivex.Observable;

/**
 * OPERADOR: filter
 * 
 * ¿Qué hace? Solo deja pasar los elementos que cumplen una condición.
 * 
 * Analogía: De una bolsa de frutas, solo sacas las rojas 🍎
 * Solo pasan los números pares (divisibles entre 2).
 */
public class FilterOperatorExample {
    public static void main(String[] args) {

        System.out.println("=== Operador FILTER ===");
        System.out.println("Entrada: 1, 2, 3, 4, 5");
        System.out.println("Condición: solo números pares");
        System.out.println("Salida:");

        Observable.just(1, 2, 3, 4, 5)             // Crea un flujo con los números 1 al 5
                .filter(item -> item % 2 == 0)       // Solo deja pasar los números pares
                .subscribe(System.out::println);      // Muestra los que pasaron el filtro

        // Salida esperada: 2, 4
    }
}
