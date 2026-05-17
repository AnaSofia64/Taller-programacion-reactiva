import io.reactivex.Observable;

/**
 * OPERADOR: zip
 * 
 * ¿Qué hace? Combina elementos de dos Observables en pares, uno a uno.
 * 
 * Analogía: Emparejas calcetines 🧦🧦
 * El primer elemento del flujo 1 se une con el primero del flujo 2,
 * el segundo con el segundo, y así sucesivamente.
 * 
 * Ejemplo: (1, "A") → "1A", (2, "B") → "2B", (3, "C") → "3C"
 */
public class ZipOperatorExample {
    public static void main(String[] args) {

        System.out.println("=== Operador ZIP ===");
        System.out.println("Flujo 1 (números): 1, 2, 3");
        System.out.println("Flujo 2 (letras): A, B, C");
        System.out.println("Salida (emparejados):");

        Observable<Integer> observable1 = Observable.just(1, 2, 3);        // Flujo de números
        Observable<String> observable2 = Observable.just("A", "B", "C");   // Flujo de letras

        Observable.zip(
                observable1,
                observable2,
                (num, letter) -> num + letter   // Une cada par: número + letra
        ).subscribe(System.out::println);        // Muestra cada par combinado

        // Salida esperada: 1A, 2B, 3C
    }
}
