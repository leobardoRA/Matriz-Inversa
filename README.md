# MatrixInverse (Java) — Gauss-Jordan

## Explicación

Se usa el método Gauss-Jordan:

1. Se concatena la matriz A con la identidad formando [A | I].
2. Se realizan operaciones elementales por filas para convertir la parte izquierda en la identidad.
3. La parte derecha resultante será A^-1, si A es invertible.

Complejidad: O(n^3) por operaciones de fila.

## Prueba de escritorio (3x3)

A = [[4,7,2],
     [3,6,1],
     [2,5,1]]

(Se realiza pivotación parcial, normalización de filas y eliminación para obtener A^-1).
Resultado esperado aproximado:
A^-1 ≈ [[1, -1, 0],
        [-1, 2, -1],
        [1, -1, 1]]  (ver salida numérica del programa)

## Uso

`javac Main.java`  
`java Main`
