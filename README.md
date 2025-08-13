# Identificar Duplicados

Este proyecto es un ejemplo sencillo en Java para identificar y centralizar personas registradas en diferentes estaciones, evitando duplicados.

## Estructura del Código

- **Persona**: Clase que representa a una persona con nombre, identificación y edad. Se sobreescriben los métodos `equals` y `hashCode` para poder comparar personas y evitar duplicados.
- **Estacion**: Clase que almacena un conjunto de personas. Permite agregar personas y obtener la lista de personas registradas.
- **Centralizador**: Clase que recibe varias estaciones, muestra las personas de cada una y finalmente muestra todas las personas procesadas, sin duplicados.
- **Main**: Clase principal que crea las estaciones, agrega personas (algunas repetidas), centraliza la información y muestra los resultados.

## ¿Cómo se eliminan los duplicados?

Los duplicados se eliminan utilizando la estructura de datos `Set` (específicamente `LinkedHashSet`) tanto en la clase `Estacion` como en la clase `Centralizador`.  
Un `Set` en Java no permite elementos repetidos. Cuando se intenta agregar una persona que ya existe (según los métodos `equals` y `hashCode` de la clase `Persona`), simplemente no se añade de nuevo.  
Esto garantiza que cada persona solo aparezca una vez, aunque se intente agregar varias veces.

## Ejecución

Al ejecutar el programa, se crean tres estaciones con diferentes personas (algunas repetidas entre estaciones o dentro de la misma). El centralizador muestra primero las personas de cada estación y luego la lista total de personas procesadas, sin duplicados.

## Ejemplo de Salida

```
Personas en estación 1:
  Persona(nombre="Juan", id=1252, edad=18)
  Persona(nombre="Raul", id=2252, edad=18)
  Persona(nombre="Janeth", id=1587, edad=18)

Personas en estación 2:
  Persona(nombre="Juan", id=1252, edad=18)
  Persona(nombre="Mery", id=3225, edad=21)
  Persona(nombre="Jenny", id=2557, edad=18)
  Persona(nombre="Janeth", id=1587, edad=18)

Personas en estación 3:
  Persona(nombre="Julio", id=2222, edad=18)
  Persona(nombre="Alex", id=2558, edad=18)
  Persona(nombre="Janeth", id=1587, edad=18)

Personas procesadas (sin duplicados):
  Persona(nombre="Juan", id=1252, edad=18)
  Persona(nombre="Raul", id=2252, edad=18)
  Persona(nombre="Janeth", id=1587, edad=18)
  Persona(nombre="Mery", id=3225, edad=21)
  Persona(nombre="Jenny", id=2557, edad=18)
  Persona(nombre="Julio", id=2222, edad=18)
  Persona(nombre="Alex", id=2558, edad)