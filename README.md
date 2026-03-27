# Colecciones en Java 🧙‍♂️📚

Este proyecto es una práctica didáctica para aprender y demostrar el uso de **arrays** y **colecciones** en Java (`List`, `Set`, `Map`, `TreeSet`, `TreeMap`) usando como ejemplo una guild de aventureros del universo de _El Señor de los Anillos_.

## Objetivo del proyecto 🎯

- Entender las diferencias entre las principales colecciones de Java.
- Ver cómo afectan el **orden**, la **unicidad** de los elementos y el **manejo de nulos**.
- Practicar operaciones básicas: añadir, eliminar, recorrer e imprimir datos almacenados en colecciones.

## Clases y métodos principales 🏗️

- `App`
  - Contiene el método `main` y es el punto de entrada de la aplicación.
  - Actualmente ejecuta `Colecciones.treeMapGuild()` para mostrar un ejemplo de `TreeMap`.

- `Colecciones`
  - `guildArray()`
    - Muestra la creación y uso de arrays de `String`.
    - Incluye un ejemplo de error de índice fuera de rango para ilustrar qué ocurre cuando se intenta acceder a una posición no válida.
  - `guildList()`
    - Demuestra el uso de `List<String>` con `ArrayList`.
    - Ejemplos de:
      - Inserción de elementos (incluyendo `null`).
      - Iteración con `foreach` y con `stream`.
      - Acceso por índice, eliminación y consulta del tamaño de la lista.
  - `guildSet()`
    - Demuestra el uso de `Set<String>` con `HashSet`.
    - Muestra que **no se permiten duplicados** y que el orden no está garantizado.
  - `guildMap()`
    - Demuestra el uso de `Map<Integer, String>` con `HashMap`.
    - Inserta pares clave-valor, accede por clave, sobrescribe valores y elimina entradas.
    - Sirve para entender cómo funcionan las claves únicas y los valores asociados.
  - `treeSetGuild()`
    - Usa un `TreeSet<String>` para almacenar aventureros **ordenados de forma natural**.
    - No permite elementos duplicados.
  - `treeMapGuild()`
    - Usa un `TreeMap<String, Integer>` para asociar nombres de aventureros con su "nivel de poder".
    - Muestra cómo el mapa se ordena automáticamente por clave y cómo recorrer sus entradas.

## Qué se aprende con este proyecto 📘

- Diferencias prácticas entre:
  - Arrays vs `List`.
  - `List` vs `Set`.
  - `HashSet` vs `TreeSet`.
  - `HashMap` vs `TreeMap`.
- Cómo afectan el tipo de colección y su implementación al orden de los datos y a la presencia de duplicados.
- Cómo iterar colecciones con `foreach` y con `stream`.

## Cómo ejecutar el proyecto ✨

1. Abre la carpeta del proyecto en tu IDE o en VS Code.
2. Compila el código (si tu entorno no lo hace automáticamente).
3. Ejecuta la clase `App`.
4. Si quieres probar otros ejemplos, cambia la llamada dentro de `main` para invocar cualquiera de los métodos estáticos de `Colecciones` (por ejemplo, `Colecciones.guildList();`, `Colecciones.guildSet();`, etc.).

## Estructura de carpetas 📂

- `src`: código fuente principal
  - `App.java`: punto de entrada de la aplicación.
  - `Colecciones.java`: clase con todos los ejemplos de arrays y colecciones.
- `bin`: archivos compilados.
- `lib`: dependencias externas (si se añaden en el futuro).

## Posibles extensiones 🔮

- Añadir más ejemplos con otros tipos de datos (clases propias en lugar de `String`).
- Mostrar búsquedas y filtros más complejos con `stream`.
- Incluir ejemplos de colecciones sincronizadas o concurrentes.

## Autor

- [**GaysperVT** - _@Algol95_](https://github.com/Algol95)

[![GaysperVT](https://github.com/Gaysper-Coder/.github/blob/main/Gayspear_Logo.png?raw=true)](https://www.twitch.tv/gayspervt)
