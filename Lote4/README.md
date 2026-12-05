## Justificación Ejercicios de Leetcode Lote 4
# MoveZeroes
Para este ejercicio solo tuve que recorrer los caracteres que no fueran un 0 hacia la posicion 0 en el array con ayuda de un contador, despjues, desde la posicion que quedo el contador, solo tuve que rellenar de 0 hasta el fin. 
# AddDigits
En este caso intente resolverlo recursivamente y aparentemento resulto bien, definí 10 casos base para cada numero entre 0 y 9, despues tome el parametro que me pasaron y lo dividi entre 10, asi tambien lo sume a su modulo, si el modulo era mayor a 9, entonces volvia a llamar al metodo y podria seguir asi hasta que retornara un numero entre 0 y 9.
# PowerOfTwo
Aqui solo tuve que comparar cada valor de 2 elevado a la i para una i entre 0 y 31, ya que es lo que decía el ejercicio de leetcode, asi si en algun momento 2 elevado a la i fuera igual a n, regresaba veradero.
# MissingNumber
En este caso, organize el arreglo con el metodo estatico sort de la clase Arrays, despues hice un for desde i=0 hasta antes de la longitud del array dado, asi despues solo hice un if donde si el numero final era el que faltaba, regresaba este ultimo, pero si no, como el array estaba organizado, compare el valor de cada posicion en el arreglo con su indice, si eran diferentes, regresaba donde existe ese desajuste.
# ValidAnagram
En este caso, inicie comprobando primero si no era anagramas, comparando sus tamaños y devolviendo false si sus tamaños no eran iguales, despues solo hice un ciclo for donde almacenaba en un String cada caracter de s, asi haciendo que si en algun momento no se cumplia que t contiene un caracter de s, regresaba falso. EN el caso de que acabara en bucle y no regresara nada, en automatico regresaba verdadero.
# FirstBadVersion
En este caso solo tuve que hacer un ciclo while donde decrementé a n hasta que fuera una buena version, así como fue la ultima version buena, la siguente fue la mala, por lo que solo tuve que regresar el n+1;
# IntersectionOfTwoArrays
Aqui se me ocurrio trabajar con Strings en lugar de Arrays, asi que solo use 2 ciclos for para pasar de los Arrays a 2 cadenas, despues hice un String auxiliar para almacenar los caracteres que cumplieran la condicion de estar en ambas cadenas y no estar ya en la cadena auxiliar, haciendo esto con ayuda de un par de bucles for anadidos, despues solo creé un nuevo array de longitud de la cadena, asi lo rellene con un bucle for y lo devolví.
# FirstUniqueCharacterInAString
Aqui primero normalize todos los caracteres, despues hice un par de bucles for anadidos para determinar cuando se cumplan 3 condiciones, la primera es que en para 2 indices i,j se cumpla que el caracter el esas posiciones sea el mismo, luego que i sea diferente de j, por ultimo, que en un String auxiliar no este ya el caracter duplicado, asi me asegure que todos los caracteres que aparecen almenos 2 veces se junten en un string, asi solo podia pasar que si la longitud de esa cadena multiplicada por 2 era igual a la longitud de la cadena original, entonces regresara -1, esto ya que si es exactamente igual, significa que todos sus caracteres estan repetidos, entonces ahora en caso de que no pase esto, buscamos con ayuda de un bucle while el primer elemento que no este en la palabra auxiliar y regresamos su indice.
