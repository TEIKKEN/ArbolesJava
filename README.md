#  Árbol Binario en Java

##  Descripción

Este proyecto consiste en la implementación de un **Árbol Binario de Búsqueda (ABB)** en Java, utilizando un programa por consola (menú interactivo).

El objetivo es comprender la estructura de los árboles y aplicar operaciones básicas como inserción, recorrido y búsqueda de datos.

---

##  Funcionalidades

El programa permite:

*  Insertar números en el árbol
*  Mostrar el recorrido **inorden** (los datos se muestran ordenados)
*  Buscar un número en el árbol e indicar si existe o no
*  Salir del programa

---

##  Estructura del Proyecto

El proyecto está dividido en tres clases:

Nodo.java → Representa cada elemento del árbol
ArbolBinario.java → Contiene la lógica del árbol (insertar, recorrer, buscar)
Main.java → Maneja el menú e interacción con el usuario

---

##  ¿Cómo funciona?

* El árbol organiza los datos de la siguiente manera:

  * Los valores menores van a la izquierda
  * Los valores mayores van a la derecha

* El recorrido **inorden** sigue este orden:

  * Izquierda → Raíz → Derecha
  * Esto permite mostrar los números de menor a mayor

---

##  Ejecución

1. Compilar los archivos:

```bash
javac Main.java
```

2. Ejecutar el programa:

```bash
java Main
```

##  Conclusión

Este proyecto permitió comprender cómo funcionan los árboles binarios, su estructura y cómo implementarlos en Java mediante recursividad y programación orientada a objetos.



