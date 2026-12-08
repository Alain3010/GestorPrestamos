# GestorPrestamos

Gestor de préstamos de material de un centro educativo (portátiles, cámaras, proyectores...).

## Qué necesidad resuelve
El centro presta material a los alumnos y necesita saber qué está disponible y quién tiene cada cosa.

Reglas de negocio (`GestorPrestamos`):
- Un material prestado no se puede volver a prestar hasta que se devuelva.
- Cada alumno puede tener como máximo **2** préstamos a la vez.
- El nombre del alumno es obligatorio.
- No se puede devolver un material que no estaba prestado.

## Dependencia externa
**Jackson** (`jackson-databind 2.18.0`): `AlmacenJson` guarda la lista de materiales en `materiales.json` y la vuelve a leer al arrancar.
JUnit 5 se usa con `scope test`, por eso no va dentro del JAR.

## Estructura Maven
```
pom.xml
src/main/java/es/tartanga/prestamos/   Principal, Material, GestorPrestamos, AlmacenJson
src/test/java/es/tartanga/prestamos/   GestorPrestamosTest, AlmacenJsonTest
.github/workflows/maven.yml           integración continua
```

## Cómo ejecutarlo
Requisitos: Java 21 y Maven.
```
mvn clean package
java -jar target/GestorPrestamos-1.0-all.jar
```
`mvn clean package` compila, pasa los tests y genera el fat JAR `target/GestorPrestamos-1.0-all.jar` (incluye Jackson).

## Integración continua
El workflow `.github/workflows/maven.yml` se ejecuta en cada push y en cada Pull Request a `main`:
descarga el código, instala Java 21, ejecuta `mvn clean package` (falla si no compila o algún test falla),
comprueba que existe el fat JAR y que contiene Jackson, y lo sube como artefacto descargable.
