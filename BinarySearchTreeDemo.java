// ============================================================
// Clase Node: representa cada nodo del árbol
// ============================================================
class Node {
    int value;   // valor almacenado en el nodo
    Node left;   // hijo izquierdo
    Node right;  // hijo derecho

    Node(int value) {
        this.value = value;
        this.left  = null;
        this.right = null;
    }
}

// ============================================================
// Clase BinarySearchTree: contiene toda la lógica del BST
// ============================================================
class BinarySearchTree {

    private Node root; // raíz del árbol

    public BinarySearchTree() {
        this.root = null;
    }

    // ----------------------------------------------------------
    // INSERT: inserta un valor respetando las reglas del BST
    //   - Menores van a la izquierda
    //   - Mayores van a la derecha
    //   - Duplicados se ignoran
    // ----------------------------------------------------------
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node node, int value) {
        // Si el nodo es null, aquí va el nuevo nodo
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left  = insertRec(node.left,  value); // va a la izquierda
        } else if (value > node.value) {
            node.right = insertRec(node.right, value); // va a la derecha
        }
        // Si value == node.value, no se inserta (duplicado)
        return node;
    }

    // ----------------------------------------------------------
    // SEARCH: retorna true si el valor existe, false si no
    // ----------------------------------------------------------
    public boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(Node node, int value) {
        if (node == null)          return false; // no encontrado
        if (value == node.value)   return true;  // encontrado
        if (value < node.value)    return searchRec(node.left,  value);
        else                       return searchRec(node.right, value);
    }

    // ----------------------------------------------------------
    // DELETE: elimina un nodo contemplando los tres casos:
    //   Caso 1 - Nodo hoja (sin hijos): se elimina directamente.
    //   Caso 2 - Nodo con un hijo: el hijo reemplaza al nodo.
    //   Caso 3 - Nodo con dos hijos: se busca el sucesor
    //            in-order (el menor valor del subárbol derecho),
    //            se copia su valor al nodo actual y se elimina
    //            ese sucesor del subárbol derecho.
    // ----------------------------------------------------------
    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private Node deleteRec(Node node, int value) {
        // Si el nodo es null, el valor no existe en el árbol
        if (node == null) {
            System.out.println("  [!] Valor " + value + " no encontrado para eliminar.");
            return null;
        }

        if (value < node.value) {
            // El valor está en el subárbol izquierdo
            node.left = deleteRec(node.left, value);

        } else if (value > node.value) {
            // El valor está en el subárbol derecho
            node.right = deleteRec(node.right, value);

        } else {
            // *** Nodo encontrado — aplicar uno de los tres casos ***

            // CASO 1: Nodo hoja (sin hijos)
            if (node.left == null && node.right == null) {
                return null; // simplemente se elimina

            // CASO 2a: Solo tiene hijo derecho
            } else if (node.left == null) {
                return node.right; // el hijo derecho sube

            // CASO 2b: Solo tiene hijo izquierdo
            } else if (node.right == null) {
                return node.left;  // el hijo izquierdo sube

            // CASO 3: Tiene dos hijos
            } else {
                // Encontrar el sucesor in-order: el menor del subárbol derecho
                int successorValue = findMin(node.right);
                // Copiar el valor del sucesor al nodo actual
                node.value = successorValue;
                // Eliminar el sucesor del subárbol derecho
                node.right = deleteRec(node.right, successorValue);
            }
        }
        return node;
    }

    // Método auxiliar: encuentra el valor mínimo en un subárbol
    private int findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    // ----------------------------------------------------------
    // RECORRIDOS
    // ----------------------------------------------------------

    // IN-ORDER: izquierda → raíz → derecha  (produce orden ascendente)
    public void inOrder() {
        System.out.print("In-Order:   ");
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.print(node.value + " ");
            inOrderRec(node.right);
        }
    }

    // PRE-ORDER: raíz → izquierda → derecha
    public void preOrder() {
        System.out.print("Pre-Order:  ");
        preOrderRec(root);
        System.out.println();
    }

    private void preOrderRec(Node node) {
        if (node != null) {
            System.out.print(node.value + " ");
            preOrderRec(node.left);
            preOrderRec(node.right);
        }
    }

    // POST-ORDER: izquierda → derecha → raíz
    public void postOrder() {
        System.out.print("Post-Order: ");
        postOrderRec(root);
        System.out.println();
    }

    private void postOrderRec(Node node) {
        if (node != null) {
            postOrderRec(node.left);
            postOrderRec(node.right);
            System.out.print(node.value + " ");
        }
    }
}

// ============================================================
// Clase principal: demuestra el funcionamiento del BST
// ============================================================
public class BinarySearchTreeDemo {

    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        // ── Inserción de valores ──────────────────────────────
        System.out.println("=== INSERCIÓN ===");
        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        for (int v : valores) {
            bst.insert(v);
            System.out.println("Insertado: " + v);
        }

        // Árbol resultante (visual):
        //         50
        //        /  \
        //      30    70
        //     / \   / \
        //   20  40 60  80

        // ── Recorridos iniciales ──────────────────────────────
        System.out.println("\n=== RECORRIDOS INICIALES ===");
        bst.inOrder();
        bst.preOrder();
        bst.postOrder();

        // ── Búsqueda ──────────────────────────────────────────
        System.out.println("\n=== BÚSQUEDA ===");
        System.out.println("¿Existe 40? " + bst.search(40));  // true
        System.out.println("¿Existe 99? " + bst.search(99));  // false

        // ── Eliminación — Caso 1: Nodo hoja (sin hijos) ───────
        System.out.println("\n=== ELIMINACIÓN — Caso 1: Nodo hoja (20) ===");
        bst.delete(20);
        bst.inOrder();

        // ── Eliminación — Caso 2: Nodo con un hijo ────────────
        // Para este caso insertamos un nodo que tenga solo un hijo
        System.out.println("\n=== ELIMINACIÓN — Caso 2: Nodo con un hijo ===");
        bst.insert(35); // 35 queda como hijo izquierdo de 40
        System.out.println("Insertado 35 (hijo de 40)");
        bst.inOrder();
        bst.delete(40); // 40 tiene solo hijo izquierdo (35)
        System.out.println("Eliminado 40 (tenía un hijo: 35)");
        bst.inOrder();

        // ── Eliminación — Caso 3: Nodo con dos hijos ──────────
        System.out.println("\n=== ELIMINACIÓN — Caso 3: Nodo con dos hijos (30) ===");
        // 30 tiene hijo izquierdo (ninguno ya) y derecho (35)
        // Reinsertamos para tener el caso claro
        bst.insert(25);
        System.out.println("Insertado 25");
        bst.inOrder();
        bst.delete(30); // 30 tiene dos hijos: 25 (izq) y 35 (der)
        System.out.println("Eliminado 30 (tenía dos hijos)");
        bst.inOrder();

        // ── Recorridos finales ────────────────────────────────
        System.out.println("\n=== RECORRIDOS FINALES ===");
        bst.inOrder();
        bst.preOrder();
        bst.postOrder();
    }
}
