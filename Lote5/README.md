## Justificación Ejercicios de Leetcode Lote 5
# FindTheDifference
Para este ejercicio solo tuve que hacer un ciclo for para verificar si cada letra en la cadena t(la mas grande) estaba en la cadena s, asi si encontraba un caracter que no estaba en ambas cadenas, guardaba ese caracter en un char y lo regresaba.
# LongestPalindrome
En este caso tuve que hacer 2 metodos, el segundo lo nombre posiblePalindromo, en este, recibe como parametro un String y regresa un booleano, logre hacerlo con la clase StringBuilder, si encontraba 2 indices distintos que al aplicarles charAt regresaran el mismo caracter, remplazaba estos por un espacio, al final solo quedaron en la cadena los que no tenian pareja, si ese numero de sobrantes era 0 o 1, regresaba verdadero, si no falso, en el metodo principal s0lo hice un while donde para que dejara de ejecutarse, tenia que encontrar una cadena con ayuda de un par de ciclos for que al aplicarle el metodo posiblePalindromo devolviera verdadero, al final, regresa la cantidad de la cadena sin las letras sin pareja.
# ThirdMaximumNumber
Aqui solo tuve, con ayuda de 2 ciclos for, obtener la cantidad de numeros que se repiten, luego cree un arreglo nuevo con la cantidad de elementos del array original menos la del contador, asi luego rellene con la ayuda de un booleano que me indicaba si el elemento estaba en el array y otro contador n, que me ayudaba a rellenar los indices del array nuevo, asi solo lo organize y devolvi el de la posicion nuevo.length-3.
# AddStrings
Este fue facil, solo converti los 2 strings a entero con elmetodo estatico parseInt, despues lo sume y el resultado lo pase a string, luego lo devolví.
# RunningSumOf1dArray
Este igual no fue muy complicado, solo cree un nuevo array de la misma longitud que el recibido, luego lo recorri mientras lo rellené, en el caso de que i=0, en ese indice lo igualé a el array recibido en ese mismo indice, para los demas, solo tuve que rellenarlo con la suma de la posición anterior en el array y el valor en el indice del array original.
# MaxConsecituveOnes
En este caso solo tuve que recorrer el arreglo con ayuda de un ciclo for y un contador, y otro entero que almacenaba solo el valor maximo de unos consecutivos que se encontrara el contador, estos se almacenaban cuando encontraba un caracter '0' o si estaba en la ultima pocicion del arreglo, al final regresabas ese entero donde se guardaba el valor maximo de 1s.
