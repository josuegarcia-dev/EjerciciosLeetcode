## Justificación Ejercicios de Leetcode Lote 2
# Climbing Stairs
Para este pequeño ejercicio solo tuve que hacer una llamada recursiva al mismo método, usando como paso base que cuando solo quede 1 escalon, regrese 1.
# MergeSortedArray
Con este ejercicio cree 2 nuevos arrays de enteros con las longitudes n y m, luego con un for rellene sus valores con los anteriores, posteriormente los uní en un array nuevo y los ordene.
# ValidPalindrome
Para este ejercicio primero normalice la cadena s, aplicandole el metodo toLowerCase y trim, así como quitandole los espacios, para los caracteres especiales, opte por saltarmelos usando el metodo isLetterOrDigit y cuando no era, saltarlo, asi compare con un ciclo while los extremos y cuando encontrara una diferencia, regresar falso.
# ExcelSheetColumnTitle
Para este ejercicio recorde los cambios de base y se me ocurrio hacerlo como un cambio de base de decimal a base 26 y cambiando cada numero por una letra, asi despues volteé esa cadena y la devolví
# RemoveDuplicatesFromSortedList
En este caso, se me ocurrio con un ciclo while y un puntero auxiliar, mientras el siguente elemento en la lista no fuera vacio, si el valor de el actual y el siguente eran el mismo, el siguente elemento se reescribia como el siguente del siguente, despues use continue, esto por si existia otro repetido, asi, si no era repetido, pasaba el puntero al siguente elemento y repetía hasta que llegara al ultimo elemento
# SameTree
En este caso use recursion, primero prepare los casos base, si las ramas p y q eran vacias, regresaba verdadero, si solo uno lo era regresaba falso, si el valor en el nodo era diferente, regresaba falso y por ultimo, si al recurir a una llamada recursiva sobre sus ramas resultaba que eran iguales, regresaba verdadero y si no, regresaba falso.
