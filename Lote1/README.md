## Justificación Ejercicios de Leetcode Lote 1
# AddBinary: 
Para este ejercicio, converti los números en binario a base 10, luego los sume en otra variable entera y lo convertí a binario otra vez con el método toBinaryString.
# PalindromeNumber: 
Para este ejercicio, converti el tipo entero en String para manejarla mejor, use un for para comparar el primer carácter con el ultimo, creciendo y decreciendo en posiciones, si en algún momento los extremos son diferentes, cambiamos el booleano a falso y lo devolvemos.
# PlusOne:
Instancie un objeto de la clase StringBuilder y con un bucle for each recorri el arreglo de enteros y concatene cada elemento de arreglo en el objeto de la clase StringBuilder, después lo pase a entero y le sume uno, ahora solo lo converti de nuevo a string y cree un nuevo arreglo que llene con un for.
# RemoveElement
Primero intente solo regresar la cantidad de elementos en el arreglo al eliminar los del numero objetivo, me di cuenta que aunque solo tenia que regresar el entero, leetcode también pedia ordenar el arrego, asi que se me ocurrió iniciar otra variable para recorrer el arreglo, lo combine con un bucle for que veriicaba cuando el bucle encontraba ese valor.
# Sqrt
Fue de los mas sencillos, solo tuve que llamar al método sqrt de la clase Math y hacer un casting porque ese método regresa un doublé y tenia que regresar un tipo entero
# TwoSum
Para este solo tuve que hacer bucle for añadido que recorriera todas las posibles sumas buscando una que resultara en el numero objetivo, si encontraba una, las almacenaba en un nuevo array de 2 enteros y los devolvía.
# LongestCommonPrefix 
Para este ejercicio, se me ocurrio comparar los primeros caracteres de cada elemento en el arreglo con el siguente para la primera comparación e ir concatenando en una variable de tipo String cada letra si es que coincidian, si es que no coincidian, rompe el bucle for y continua con la siguente posicion en el arreglo, a partid de la segunda posicion de el arreglo lo compare directamente con la variable que ya tenia en prefijo mas largo entre las 2 cadenas anteriores.
