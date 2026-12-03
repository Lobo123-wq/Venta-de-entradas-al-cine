# Venta de entradas al cine

## Estructura
- `src/App.java`: clase principal. Solicita los datos y llama a los métodos de la biblioteca.
- `src/Bibliotecas/Metodos.java`: biblioteca propia con los métodos solicitados.
- `bin/`: ubicación de los archivos compilados.
- `lib/`: espacio para bibliotecas externas (este ejercicio no requiere ninguna).
- `.vscode/`: configuración del proyecto para Visual Studio Code.

## Compilar y ejecutar
Desde la carpeta principal del proyecto:

```bash
javac -encoding UTF-8 -d bin src/Bibliotecas/Metodos.java src/App.java
java -cp bin App
```
