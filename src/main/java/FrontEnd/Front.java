package FrontEnd;

import ArbolBinario.ArbolBusquedaBinaria;
import ColaEnlazada.Cola;

public class Front extends javax.swing.JFrame {
    
    private ArbolBusquedaBinaria<Integer> arbolEnteroB;
    private ArbolBusquedaBinaria<String> arbolArrayB;
    private Arbol<Integer> arbolEnteroF;
    private Arbol<String> arbolArrayF;

    public Front() {
        initComponents();
        initMyComponents();
        imprimirArbolEntero(arbolEnteroB.levelOrder());
    }

    private void initMyComponents() {
        arbolEnteroB = new ArbolBusquedaBinaria<>();
        arbolArrayB = new ArbolBusquedaBinaria<>();
        Integer[] insertInt = new Integer[]{
            28, 55, 70, 13, 33, 60, 90, 76, 5, 20, 30, 38, 63, 80, 100, 2, 10, 18, 25, 35, 40, 65, 75, 95, 1000, 1, 0
        };

        for (Integer numero : insertInt) {
            arbolEnteroB.insert(numero);
        }
        
        Cola<ArbolBinario.Nodo<Integer>> colaTemp = arbolEnteroB.levelOrder();
        System.out.println("Tamaño de la cola: " + colaTemp.size() + "\n");
        while (!colaTemp.isEmpty()) {
            System.out.print(colaTemp.dequeue().getDato().dato + ", ");
        }
        System.out.println("\nAltura del árbol: " + arbolEnteroB.height());
        System.out.println("Profundidad de: " + arbolEnteroB.depth(76));
    }
    
    private void imprimirArbolEntero(Cola<ArbolBinario.Nodo<Integer>> recorrido){
        arbolEnteroF = new Arbol<>(arbolEnteroB, recorrido);
        jDesktopPane1.add(arbolEnteroF);
    }
    
    private void imprimirArbolArray(Cola<ArbolBinario.Nodo<String>> recorrido){
        arbolArrayF = new Arbol<>(arbolArrayB, recorrido);
        jDesktopPane1.add(arbolArrayF);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(700, 500));

        jDesktopPane1.setMinimumSize(new java.awt.Dimension(700, 500));
        jDesktopPane1.setPreferredSize(new java.awt.Dimension(700, 500));
        jDesktopPane1.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jDesktopPane1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Front().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane jDesktopPane1;
    // End of variables declaration//GEN-END:variables
}
