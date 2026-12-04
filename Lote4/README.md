## Justificación Ejercicios de Leetcode Lote 4
# MoveZeroes
Para este ejercicio solo tuve que recorrer los caracteres que no fueran un 0 hacia la posicion 0 en el array con ayuda de un contador, despjues, desde la posicion que quedo el contador, solo tuve que rellenar de 0 hasta el fin. 
# AddDigits
En este caso intente resolverlo recursivamente y aparentemento resulto bien, definí 10 casos base para cada numero entre 0 y 9, despues tome el parametro que me pasaron y lo dividi entre 10, asi tambien lo sume a su modulo, si el modulo era mayor a 9, entonces volvia a llamar al metodo y podria seguir asi hasta que retornara un numero entre 0 y 9.
