## Justificación Ejercicios de Leetcode Lote 3
# ContainsDuplicate
Para este ejercicio solo tuve que comparar cada elemento en el arreglo con todos los posteriores, si se llegaba a dar la condicion de que el valor dos enteros es el mismo, hacia que el booleano fuera verdadero, también evité que comparara la misma posicion en un arreglo con sgigo mismo.
# NumberOfOneBits
En este caso solo tuve que usar el metodo .toBinaryString de la clase Integer para pasar el parametro recibido a base 2, asi solo tuve que recorrer el string con un bucle for contando cada vez que aparecía un 1 y retornando esa cuanta;
