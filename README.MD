# Taller sobre Operadores de Programación Reactiva

## Estudiantes:
Ana Sofia Rodriguez · Juan Camilo Silva

## Objetivo

El objetivo de este taller es aprender a utilizar al menos cinco operadores de programación reactiva utilizando RxJava o Reactor. Implementaremos ejemplos prácticos que muestran cómo estos operadores transforman y manejan flujos de datos de manera reactiva. Además, los estudiantes crearán su propio ejemplo para aplicar lo aprendido.

## Pre-requisitos

- Conocimientos básicos de Java.
- Familiaridad con conceptos de programación reactiva.
- Tener configurado un entorno de desarrollo con RxJava o Reactor.

## Paso 1: Configuración del Proyecto

### Configuración del `pom.xml` para RxJava

Asegúrate de tener las siguientes dependencias en tu archivo `pom.xml`:

xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>
    <artifactId>reactive-operators</artifactId>
    <version>1.0-SNAPSHOT</version>

    <dependencies>
        <!-- RxJava -->
        <dependency>
            <groupId>io.reactivex.rxjava2</groupId>
            <artifactId>rxjava</artifactId>
            <version>2.2.21</version>
        </dependency>

        <!-- Reactor Core -->
        <dependency>
            <groupId>io.projectreactor</groupId>
            <artifactId>reactor-core</artifactId>
            <version>3.4.11</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.8.1</version>
                <configuration>
                    <source>1.8</source>
                    <target>1.8</target>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

## Paso 2: Ejemplos de Operadores en RxJava

### 1. `map`

Transforma los elementos emitidos aplicando una función.

```java
import io.reactivex.Observable;

public class MapOperatorExample {
    public static void main(String[] args) {
        Observable.just(1, 2, 3, 4, 5)
                .map(item -> item * 2)
                .subscribe(System.out::println);
    }
}
```

### 2. `filter`

Filtra los elementos emitidos en función de una condición.

```java
import io.reactivex.Observable;

public class FilterOperatorExample {
    public static void main(String[] args) {
        Observable.just(1, 2, 3, 4, 5)
                .filter(item -> item % 2 == 0)
                .subscribe(System.out::println);
    }
}
```

### 3. `flatMap`

Transforma cada elemento emitido en un `Observable` y aplana estos `Observables` en una secuencia única.

```java
import io.reactivex.Observable;

public class FlatMapOperatorExample {
    public static void main(String[] args) {
        Observable.just(1, 2, 3)
                .flatMap(item -> Observable.just(item * 10, item * 20))
                .subscribe(System.out::println);
    }
}
```

### 4. `merge`

Combina múltiples `Observables` emitiendo los elementos en el orden en que se producen.

```java
import io.reactivex.Observable;

public class MergeOperatorExample {
    public static void main(String[] args) {
        Observable<Integer> observable1 = Observable.just(1, 3, 5);
        Observable<Integer> observable2 = Observable.just(2, 4, 6);

        Observable.merge(observable1, observable2)
                .subscribe(System.out::println);
    }
}
```

### 5. `zip`

Combina los elementos de múltiples `Observables` emitiéndolos en pares.

```java
import io.reactivex.Observable;

public class ZipOperatorExample {
    public static void main(String[] args) {
        Observable<Integer> observable1 = Observable.just(1, 2, 3);
        Observable<String> observable2 = Observable.just("A", "B", "C");

        Observable.zip(observable1, observable2, (num, letter) -> num + letter)
                .subscribe(System.out::println);
    }
}
```

## Paso 3: Ejemplos de Operadores en Reactor

### 1. `map`

Transforma los elementos emitidos aplicando una función.

```java
import reactor.core.publisher.Flux;

public class MapOperatorExample {
    public static void main(String[] args) {
        Flux.just(1, 2, 3, 4, 5)
                .map(item -> item * 2)
                .subscribe(System.out::println);
    }
}
```

### 2. `filter`

Filtra los elementos emitidos en función de una condición.

```java
import reactor.core.publisher.Flux;

public class FilterOperatorExample {
    public static void main(String[] args) {
        Flux.just(1, 2, 3, 4, 5)
                .filter(item -> item % 2 == 0)
                .subscribe(System.out::println);
    }
}
```

### 3. `flatMap`

Transforma cada elemento emitido en un `Publisher` y aplana estos `Publishers` en una secuencia única.

```java
import reactor.core.publisher.Flux;

public class FlatMapOperatorExample {
    public static void main(String[] args) {
        Flux.just(1, 2, 3)
                .flatMap(item -> Flux.just(item * 10, item * 20))
                .subscribe(System.out::println);
    }
}
```

### 4. `merge`

Combina múltiples `Publishers` emitiendo los elementos en el orden en que se producen.

```java
import reactor.core.publisher.Flux;

public class MergeOperatorExample {
    public static void main(String[] args) {
        Flux<Integer> flux1 = Flux.just(1, 3, 5);
        Flux<Integer> flux2 = Flux.just(2, 4, 6);

        Flux.merge(flux1, flux2)
                .subscribe(System.out::println);
    }
}
```

### 5. `zip`

Combina los elementos de múltiples `Publishers` emitiéndolos en pares.

```java
import reactor.core.publisher.Flux;

public class ZipOperatorExample {
    public static void main(String[] args) {
        Flux<Integer> flux1 = Flux.just(1, 2, 3);
        Flux<String> flux2 = Flux.just("A", "B", "C");

        Flux.zip(flux1, flux2, (num, letter) -> num + letter)
                .subscribe(System.out::println);
    }
}
```

## Paso 4: Ejemplo Propio — Sistema de Calificaciones Estudiantiles

**Desarrollado por:** Ana · Sofia · Juan Camilo

### Caso de Uso

Procesamiento de calificaciones de estudiantes usando programación reactiva. El sistema filtra aprobados, convierte notas a escala de 100, asigna menciones, combina grupos y empareja diplomas.

### Operadores utilizados

| Operador | Uso en el ejemplo |
|---|---|
| `filter` | Filtra estudiantes con nota ≥ 3.0 |
| `map` | Convierte la nota a escala de 100 |
| `flatMap` | Genera nota + mención por estudiante |
| `merge` | Une el grupo A y el grupo B |
| `zip` | Asigna código de diploma a cada aprobado |

### Código

```java
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.List;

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

        // Grupo A - Ana, Sofia, Juan Camilo y otros
        List<Estudiante> grupoA = Arrays.asList(
                new Estudiante("Ana",         4.5),
                new Estudiante("Carlos",      2.8),   // Reprobó ❌
                new Estudiante("Sofia",       3.9),
                new Estudiante("Luis",        1.5),   // Reprobó ❌
                new Estudiante("Juan Camilo", 4.8)
        );

        // Grupo B
        List<Estudiante> grupoB = Arrays.asList(
                new Estudiante("Pedro", 3.2),
                new Estudiante("Laura", 4.1)
        );

        System.out.println("==========================================");
        System.out.println("  SISTEMA DE CALIFICACIONES ESTUDIANTILES");
        System.out.println("  Ana · Sofia · Juan Camilo");
        System.out.println("==========================================\n");

        // OPERADOR 1: filter — solo aprobados
        System.out.println("--- OPERADOR 1: filter (solo aprobados) ---");
        Observable<Estudiante> aprobadosA = Observable.fromIterable(grupoA)
                .filter(e -> e.nota >= 3.0);
        aprobadosA.subscribe(e ->
                System.out.println("  Aprobado: " + e.nombre + " | Nota: " + e.nota));

        // OPERADOR 2: map — nota en escala 100
        System.out.println("\n--- OPERADOR 2: map (nota en escala 100) ---");
        Observable.fromIterable(grupoA)
                .filter(e -> e.nota >= 3.0)
                .map(e -> e.nombre + ": " + (e.nota * 20) + "/100")
                .subscribe(r -> System.out.println("  " + r));

        // OPERADOR 3: flatMap — nota + mención
        System.out.println("\n--- OPERADOR 3: flatMap (nota + mención) ---");
        Observable.fromIterable(grupoA)
                .filter(e -> e.nota >= 3.0)
                .flatMap(e -> {
                    String mencion = e.nota >= 4.5 ? "🏆 Distinción" :
                                     e.nota >= 4.0 ? "⭐ Meritorio" : "✅ Aprobado";
                    return Observable.just(
                            "  Estudiante: " + e.nombre,
                            "  Mención: " + mencion + "\n"
                    );
                })
                .subscribe(System.out::println);

        // OPERADOR 4: merge — grupo A + grupo B
        System.out.println("\n--- OPERADOR 4: merge (grupo A + grupo B) ---");
        Observable<Estudiante> aprobadosB = Observable.fromIterable(grupoB)
                .filter(e -> e.nota >= 3.0);
        Observable<Estudiante> todosAprobados = Observable.merge(aprobadosA, aprobadosB);
        todosAprobados.subscribe(e ->
                System.out.println("  " + e.nombre + " aprobó con " + e.nota));

        // OPERADOR 5: zip — estudiante + código de diploma
        System.out.println("\n--- OPERADOR 5: zip (estudiante + código diploma) ---");
        Observable<String> codigos = Observable.just(
                "DIP-001", "DIP-002", "DIP-003", "DIP-004", "DIP-005");
        Observable.zip(
                todosAprobados,
                codigos,
                (e, codigo) -> e.nombre + " → Diploma: " + codigo
        ).subscribe(r -> System.out.println("  " + r));

        System.out.println("\n==========================================");
        System.out.println("  FIN DEL PROCESAMIENTO");
        System.out.println("==========================================");
    }
}
```

## Paso 5: Resumen y Conclusión

### Resumen del Taller

- Aprendimos a utilizar cinco operadores fundamentales en programación reactiva: `map`, `filter`, `flatMap`, `merge`, y `zip`.
- Implementamos ejemplos prácticos en RxJava y Reactor para entender cómo transformar y manejar flujos de datos de manera reactiva.
- Ana, Sofia y Juan Camilo crearon su propio ejemplo basado en un sistema de calificaciones estudiantiles.

### Conclusión

La programación reactiva es una poderosa herramienta para manejar flujos de datos asíncronos y event-driven. Los operadores que hemos explorado son solo una muestra de las capacidades de RxJava y Reactor. Continuar explorando y practicando con estos y otros operadores te permitirá construir aplicaciones reactivas más robustas y eficientes.

## Ejecución del Taller

1. Configura tu entorno de desarrollo con las dependencias necesarias.
2. Implementa y ejecuta cada ejemplo de operador en RxJava y Reactor.
3. Crea y comparte tu propio ejemplo utilizando los operadores aprendidos.
4. Experimenta con otros operadores y casos de uso para profundizar en tu comprensión de la programación reactiva.

Este taller proporciona una base sólida para comenzar a trabajar con operadores en programación reactiva y fomenta la creación de ejemplos propios para reforzar el aprendizaje.