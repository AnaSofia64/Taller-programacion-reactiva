import io.reactivex.Observable;
import java.util.Arrays;
import java.util.List;

/**
 * =====================================================
 * EJEMPLO PROPIO - PASO 4 DEL TALLER
 * =====================================================
 * 
 * CASO DE USO: Sistema de procesamiento de calificaciones estudiantiles
 * 
 * Escenario: Tenemos una lista de estudiantes con sus notas.
 * Queremos:
 *   1. Filtrar los que aprobaron (nota >= 3.0)
 *   2. Convertir la nota a escala de 100
 *   3. Asignarles una mención según su nota
 *   4. Combinar con un segundo grupo de estudiantes
 *   5. Emparejar estudiantes con sus códigos de diploma
 * 
 * Operadores usados: filter, map, flatMap, merge, zip
 */

// Clase que representa un estudiante
class Estudiante {
    String nombre;
    double nota;

    public Estudiante(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }
}

public class CustomExample {
    public static void main(String[] args) {

        // ─── Lista de estudiantes grupo A ───
        List<Estudiante> grupoA = Arrays.asList(
                new Estudiante("Ana",    4.5),
                new Estudiante("Carlos", 2.8),   // Reprobó ❌
                new Estudiante("Maria",  3.9),
                new Estudiante("Luis",   1.5),   // Reprobó ❌
                new Estudiante("Sofia",  4.8)
        );

        // ─── Lista de estudiantes grupo B ───
        List<Estudiante> grupoB = Arrays.asList(
                new Estudiante("Pedro",  3.2),
                new Estudiante("Laura",  4.1)
        );

        System.out.println("==========================================");
        System.out.println("  SISTEMA DE CALIFICACIONES ESTUDIANTILES");
        System.out.println("==========================================\n");


        // ─────────────────────────────────────────
        // OPERADOR 1: filter
        // Solo dejamos pasar los estudiantes que aprobaron (nota >= 3.0)
        // ─────────────────────────────────────────
        System.out.println("--- OPERADOR 1: filter (solo aprobados) ---");

        Observable<Estudiante> aprobadosA = Observable.fromIterable(grupoA)
                .filter(e -> e.nota >= 3.0);  // Solo pasan los que tienen nota >= 3.0

        aprobadosA.subscribe(e ->
                System.out.println("  Aprobado: " + e.nombre + " | Nota: " + e.nota));


        // ─────────────────────────────────────────
        // OPERADOR 2: map
        // Convertimos la nota de escala 5.0 a escala de 100
        // ─────────────────────────────────────────
        System.out.println("\n--- OPERADOR 2: map (nota en escala 100) ---");

        Observable.fromIterable(grupoA)
                .filter(e -> e.nota >= 3.0)                      // Primero filtramos aprobados
                .map(e -> e.nombre + ": " + (e.nota * 20) + "/100") // Convertimos nota a escala 100
                .subscribe(resultado -> System.out.println("  " + resultado));


        // ─────────────────────────────────────────
        // OPERADOR 3: flatMap
        // Cada estudiante aprobado genera dos mensajes: su nota y su mención
        // ─────────────────────────────────────────
        System.out.println("\n--- OPERADOR 3: flatMap (nota + mención) ---");

        Observable.fromIterable(grupoA)
                .filter(e -> e.nota >= 3.0)
                .flatMap(e -> {
                    // Determinamos la mención según la nota
                    String mencion = e.nota >= 4.5 ? "🏆 Distinción" :
                                     e.nota >= 4.0 ? "⭐ Meritorio" : "✅ Aprobado";

                    // Cada estudiante genera DOS mensajes en el flujo
                    return Observable.just(
                            "  Estudiante: " + e.nombre,
                            "  Mención: " + mencion + "\n"
                    );
                })
                .subscribe(System.out::println);


        // ─────────────────────────────────────────
        // OPERADOR 4: merge
        // Combinamos los aprobados del grupo A y grupo B en un solo flujo
        // ─────────────────────────────────────────
        System.out.println("\n--- OPERADOR 4: merge (grupo A + grupo B) ---");

        Observable<Estudiante> aprobadosB = Observable.fromIterable(grupoB)
                .filter(e -> e.nota >= 3.0);

        Observable<Estudiante> todosAprobados = Observable.merge(aprobadosA, aprobadosB);

        todosAprobados.subscribe(e ->
                System.out.println("  " + e.nombre + " aprobó con " + e.nota));


        // ─────────────────────────────────────────
        // OPERADOR 5: zip
        // Emparejamos cada estudiante aprobado con su código de diploma
        // ─────────────────────────────────────────
        System.out.println("\n--- OPERADOR 5: zip (estudiante + código diploma) ---");

        // Códigos de diploma para asignar
        Observable<String> codigos = Observable.just("DIP-001", "DIP-002", "DIP-003",
                                                      "DIP-004", "DIP-005");

        Observable.zip(
                todosAprobados,                                     // Flujo de aprobados
                codigos,                                            // Flujo de códigos
                (e, codigo) -> e.nombre + " → Diploma: " + codigo  // Une cada par
        ).subscribe(resultado -> System.out.println("  " + resultado));

        System.out.println("\n==========================================");
        System.out.println("  FIN DEL PROCESAMIENTO");
        System.out.println("==========================================");
    }
}
