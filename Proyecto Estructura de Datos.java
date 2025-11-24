import java.util.*;

class Nodo<T extends Comparable<T>> {
    T dato;
    Nodo<T> izq, der;

    Nodo(T dato) {
        this.dato = dato;
        izq = der = null;
    }
}

class ArbolBST<T extends Comparable<T>> {
    Nodo<T> raiz;

    public void insertar(T dato) {
        raiz = insertarNodo(raiz, dato);
    }

    private Nodo<T> insertarNodo(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return new Nodo<>(dato);
        }
        if (dato.compareTo(nodo.dato) < 0) {
            nodo.izq = insertarNodo(nodo.izq, dato);
        } else if (dato.compareTo(nodo.dato) > 0) {
            nodo.der = insertarNodo(nodo.der, dato);
        }
        return nodo;
    }

    public List<T> buscar(T dato) {
        List<T> camino = new ArrayList<>();
        Nodo<T> actual = raiz;
        while (actual != null) {
            camino.add(actual.dato);
            if (dato.equals(actual.dato)) {
                break;
            } else if (dato.compareTo(actual.dato) < 0) {
                actual = actual.izq;
            } else {
                actual = actual.der;
            }
        }
        return camino;
    }

    public void eliminar(T dato) {
        raiz = eliminarNodo(raiz, dato);
    }

    private Nodo<T> eliminarNodo(Nodo<T> nodo, T dato) {
        if (nodo == null) return null;
        
        if (dato.compareTo(nodo.dato) < 0) {
            nodo.izq = eliminarNodo(nodo.izq, dato);
        } else if (dato.compareTo(nodo.dato) > 0) {
            nodo.der = eliminarNodo(nodo.der, dato);
        } else {
            if (nodo.izq == null) return nodo.der;
            if (nodo.der == null) return nodo.izq;
            
            Nodo<T> minNodo = encontrarMin(nodo.der);
            nodo.dato = minNodo.dato;
            nodo.der = eliminarNodo(nodo.der, minNodo.dato);
        }
        return nodo;
    }

    private Nodo<T> encontrarMin(Nodo<T> nodo) {
        while (nodo.izq != null) {
            nodo = nodo.izq;
        }
        return nodo;
    }

    public void mostrarInorden() {
        mostrarInordenRec(raiz);
        System.out.println();
    }
    
    private void mostrarInordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            mostrarInordenRec(nodo.izq);
            System.out.print(nodo.dato + " ");
            mostrarInordenRec(nodo.der);
        }
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    ARBOLES BINARIOS DE BUSQUEDA");
        System.out.println("========================================\n");
        
        ArbolBST<Integer> arbolA = new ArbolBST<>();
        int[] datosA = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        System.out.println("Creando Arbol A...");
        for (int n : datosA) {
            arbolA.insertar(n);
        }
        System.out.print("Arbol A: ");
        arbolA.mostrarInorden();

        ArbolBST<Integer> arbolB = new ArbolBST<>();
        int[] datosB = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};
        System.out.println("Creando Arbol B...");
        for (int n : datosB) {
            arbolB.insertar(n);
        }
        System.out.print("Arbol B: ");
        arbolB.mostrarInorden();

        ArbolBST<Character> arbolC = new ArbolBST<>();
        char[] datosC = {'A','Y','E','F','G','X','W','U','Z','R','B'};
        System.out.println("Creando Arbol C...");
        for (char c : datosC) {
            arbolC.insertar(c);
        }
        System.out.print("Arbol C: ");
        arbolC.mostrarInorden();

        boolean seguir = true;
        while (seguir) {
            System.out.println("\n========================================");
            System.out.println("              MENU");
            System.out.println("========================================");
            System.out.println("1. Buscar en Arbol A");
            System.out.println("2. Buscar en Arbol B");
            System.out.println("3. Buscar en Arbol C");
            System.out.println("4. Insertar en Arbol A");
            System.out.println("5. Insertar en Arbol B");
            System.out.println("6. Insertar en Arbol C");
            System.out.println("7. Eliminar en Arbol A");
            System.out.println("8. Eliminar en Arbol B");
            System.out.println("9. Eliminar en Arbol C");
            System.out.println("10. Ver arboles");
            System.out.println("0. Salir");
            System.out.print("\nOpcion: ");
            
            int op = leerEntero();
            
            switch (op) {
                case 1:
                    buscarNumero(arbolA, "A");
                    break;
                case 2:
                    buscarNumero(arbolB, "B");
                    break;
                case 3:
                    buscarLetra(arbolC);
                    break;
                case 4:
                    insertarNumero(arbolA, "A");
                    break;
                case 5:
                    insertarNumero(arbolB, "B");
                    break;
                case 6:
                    insertarLetra(arbolC);
                    break;
                case 7:
                    eliminarNumero(arbolA, "A");
                    break;
                case 8:
                    eliminarNumero(arbolB, "B");
                    break;
                case 9:
                    eliminarLetra(arbolC);
                    break;
                case 10:
                    verArboles(arbolA, arbolB, arbolC);
                    break;
                case 0:
                    seguir = false;
                    System.out.println("\nPrograma terminado!");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
        sc.close();
    }

    static void buscarNumero(ArbolBST<Integer> arbol, String nombre) {
        System.out.print("\nNumero a buscar: ");
        int num = leerEntero();
        List<Integer> camino = arbol.buscar(num);
        System.out.print("Camino: " + camino);
        if (camino.size() > 0 && camino.get(camino.size()-1).equals(num)) {
            System.out.println(" -> ENCONTRADO");
        } else {
            System.out.println(" -> NO ENCONTRADO");
        }
    }

    static void insertarNumero(ArbolBST<Integer> arbol, String nombre) {
        System.out.print("\nNumero a insertar: ");
        int num = leerEntero();
        arbol.insertar(num);
        System.out.println("Insertado: " + num);
        System.out.print("Arbol " + nombre + ": ");
        arbol.mostrarInorden();
    }

    static void eliminarNumero(ArbolBST<Integer> arbol, String nombre) {
        System.out.print("\nNumero a eliminar: ");
        int num = leerEntero();
        arbol.eliminar(num);
        System.out.println("Eliminado: " + num);
        System.out.print("Arbol " + nombre + ": ");
        arbol.mostrarInorden();
    }

    static void buscarLetra(ArbolBST<Character> arbol) {
        System.out.print("\nLetra a buscar: ");
        char letra = leerCaracter();
        List<Character> camino = arbol.buscar(letra);
        System.out.print("Camino: " + camino);
        if (camino.size() > 0 && camino.get(camino.size()-1).equals(letra)) {
            System.out.println(" -> ENCONTRADO");
        } else {
            System.out.println(" -> NO ENCONTRADO");
        }
    }

    static void insertarLetra(ArbolBST<Character> arbol) {
        System.out.print("\nLetra a insertar: ");
        char letra = leerCaracter();
        arbol.insertar(letra);
        System.out.println("Insertado: " + letra);
        System.out.print("Arbol C: ");
        arbol.mostrarInorden();
    }

    static void eliminarLetra(ArbolBST<Character> arbol) {
        System.out.print("\nLetra a eliminar: ");
        char letra = leerCaracter();
        arbol.eliminar(letra);
        System.out.println("Eliminado: " + letra);
        System.out.print("Arbol C: ");
        arbol.mostrarInorden();
    }

    static void verArboles(ArbolBST<Integer> arbolA, ArbolBST<Integer> arbolB, ArbolBST<Character> arbolC) {
        System.out.println("\n--- Arboles actuales ---");
        System.out.print("Arbol A: ");
        arbolA.mostrarInorden();
        System.out.print("Arbol B: ");
        arbolB.mostrarInorden();
        System.out.print("Arbol C: ");
        arbolC.mostrarInorden();
    }

    static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un numero: ");
            sc.next();
        }
        int n = sc.nextInt();
        sc.nextLine();
        return n;
    }

    static char leerCaracter() {
        String txt = sc.nextLine().trim().toUpperCase();
        while (txt.length() == 0) {
            System.out.print("Ingrese una letra: ");
            txt = sc.nextLine().trim().toUpperCase();
        }
        return txt.charAt(0);
    }
}
