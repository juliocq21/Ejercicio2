/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ordenador;

/**
 *
 * @author user
 */
public class Ordenador {

private int[] lista;

    // Constructor
    public Ordenador(int[] lista) {
        this.lista = lista;
    }

    // Método de ordenamiento burbuja
    public void ordenarBurbuja() {
        int n = lista.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (lista[j] > lista[j + 1]) {
                    // Intercambiar los elementos
                    int temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
    }

    // Método para mostrar la lista
    public void mostrarLista() {
        System.out.print("Lista: ");
        for (int num : lista) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] numeros = {5, 2, 9, 1, 5, 6};

        Ordenador ordenador = new Ordenador(numeros);

        System.out.println("Antes de ordenar:");
        ordenador.mostrarLista();

        ordenador.ordenarBurbuja();

        System.out.println("Después de ordenar:");
        ordenador.mostrarLista();
    }
    
}
