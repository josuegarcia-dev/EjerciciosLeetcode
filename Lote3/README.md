## Justificación Ejercicios de Leetcode Lote 3
# ContainsDuplicate
Para este ejercicio solo tuve que comparar cada elemento en el arreglo con todos los posteriores, si se llegaba a dar la condicion de que el valor dos enteros es el mismo, hacia que el booleano fuera verdadero, también evité que comparara la misma posicion en un arreglo con sgigo mismo.
# NumberOfOneBits
En este caso solo tuve que usar el metodo .toBinaryString de la clase Integer para pasar el parametro recibido a base 2, asi solo tuve que recorrer el string con un bucle for contando cada vez que aparecía un 1 y retornando esa cuanta;
# MajorityElement
Aqui dieron a entender en leetcode que siempre existiria un elemento que este mas que siempre seria mayoria en el array de solo 2 enteros repetidos, solo tuve que organizarlos por orden y comparar por los extremos, cuando fueran iguales los extremos, guardaba ese entero y lo regresaba.
# ReverseBits
Ahí, de primeras me di cuenta que el resuntado no podia regresarlo solamente como un int, porque se estaría desbordando, asi que tras varios errores, me di cuenta que le metodo .toBinaryString no agrega los 0 de la izquierda, asi que se los añadi con un bucle while y luego lo volteé con un for y para acabar lo regrese a base decimal con un long y luego lo retorne a entero haciendo un casting.
# ExcelSheetColumnNumber
En este ejercicio use lo que ya tenia del lote 2, asi con silo un ciclo while y un booleano, busque directamente cuando se cumpliera que un numero que se fuera incrementado, al aplicarle el metodo usado en el lote 2, fuera igual a la cadena que nos pasaban por parametro del metodo.
# ContainsDuplicateII
Aqui solo tuve que agregar la condicion que el valor absoluto de la resta de los indices es <= que el entero que nos pasaron por patrametros.
