## Justificación Ejercicios de Leetcode Lote 6 (1 del nivel Medio)
# ReverseInteger
En este caso solo tuve que hacer un toString de el entero dado y con ayuda de la clase StringBuilder y un ciclo for que va desde la ultima pocicion en el numero hasta 0; posteriormente, con ayuda de un booleano que determine su estado anteriormente, agrege un - al inicio de la cadena si es que el numero era negativo, asi despues, lo aplique un parseInt de la cadena y regrese eso.
# ContainerWithMostWater
En este caso use un par de bucles for anidados donde j siempre era mas grande que i y un maximo que registraba los valores que ya teníamos, así si el arreglo en la pocicion i era mayor o igual que en la posicion j y el valor maximo al momento era menor que el arreglo en j por la diferencia en los indices, almacenaba ese ultimo valor.
