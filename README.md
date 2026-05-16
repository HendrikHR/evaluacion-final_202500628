## Árbol Binario de Búsqueda (BST) — Fase 2

**Curso:** Estructuras de Datos  
**Fase:** 2 — Implementación práctica  
**Lenguaje:** Java

## Descripción del proyecto

Implementación desde cero de un **Árbol Binario de Búsqueda (BST)** en Java que almacena números enteros.  
No se utilizan librerías nativas como `TreeMap` o `TreeSet`. Toda la lógica está construida manualmente usando nodos enlazados.

El proyecto consta de tres clases dentro de un único archivo:

| Clase | Responsabilidad |
| --- | --- |
| `Node` | Representa cada nodo con `value`, `left` y `right` |
| `BinarySearchTree` | Contiene toda la lógica del árbol |
| `BinarySearchTreeDemo` | Clase principal con el método `main` |

## Métodos implementados

### `insert(int value)`

Inserta un valor en la posición correcta respetando las reglas del BST:

*   Menores al nodo actual → van a la izquierda.
*   Mayores al nodo actual → van a la derecha.
*   Duplicados son ignorados.

### `search(int value)`

Retorna `true` si el valor existe en el árbol, `false` si no.

### `delete(int value)`

Elimina un nodo contemplando los tres casos críticos:

*   **Caso 1 — Nodo hoja (sin hijos):** se elimina directamente retornando `null`.
*   **Caso 2 — Nodo con un hijo:** el único hijo sube y reemplaza al nodo eliminado.
*   **Caso 3 — Nodo con dos hijos:** se busca el **sucesor in-order** (el valor mínimo del subárbol derecho), se copia su valor al nodo actual y luego se elimina ese sucesor.

### Recorridos

| Método | Orden de visita | Resultado |
| --- | --- | --- |
| `inOrder()` | Izquierda → Raíz → Derecha | Valores en orden ascendente |
| `preOrder()` | Raíz → Izquierda → Derecha | Útil para copiar el árbol |
| `postOrder()` | Izquierda → Derecha → Raíz | Útil para eliminar el árbol |

## Instrucciones para compilar y ejecutar

### Requisitos

*   Tener instalado **Java JDK 8 o superior**.
*   Verificar con: `java -version`

### Compilar

```plaintext
javac BinarySearchTreeDemo.java
```

### Ejecutar

```plaintext
java BinarySearchTreeDemo
```

### Salida esperada (resumen)

```plaintext
=== INSERCIÓN ===
Insertado: 50
Insertado: 30
...

=== RECORRIDOS INICIALES ===
In-Order:   20 30 40 50 60 70 80
Pre-Order:  50 30 20 40 70 60 80
Post-Order: 20 40 30 60 80 70 50

=== BÚSQUEDA ===
¿Existe 40? true
¿Existe 99? false

=== ELIMINACIÓN — Caso 1: Nodo hoja (20) ===
...
=== ELIMINACIÓN — Caso 2: Nodo con un hijo ===
...
=== ELIMINACIÓN — Caso 3: Nodo con dos hijos (30) ===
...
```

## Complejidad Big-O

### Operaciones: `insert`, `search`, `delete`

| Caso | Complejidad | Descripción |
| --- | --- | --- |
| **Promedio** | **O(log n)** | El árbol está balanceado. Cada comparación descarta la mitad del árbol, similar a una búsqueda binaria. |
| **Peor caso** | **O(n)** | El árbol está completamente desbalanceado (ej. insertar valores en orden ascendente genera una lista enlazada). |

### Recorridos

| Operación | Complejidad |
| --- | --- |
| `inOrder`, `preOrder`, `postOrder` | **O(n)** — se visita cada nodo exactamente una vez. |

### Espacio auxiliar

*   **O(h)** donde `h` es la altura del árbol (por la pila de recursión).
*   Promedio: O(log n) — Peor caso: O(n).

## Video de demostración

\> 🎥 **Enlace del video:** https://youtu.be/wIEOnimYPbs?si=XW8U1rxUwsekJpJK  
\> Plataforma: YouTube   
\> Duración máxima: 5 minutos

## Estructura del proyecto

```plaintext
evaluacion-final_202500628/
├── BinarySearchTreeDemo.java   ← Código fuente principal
├── README.md                   ← Este archivo
```