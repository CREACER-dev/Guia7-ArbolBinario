package FrontEnd;

import ArbolBinario.*;
import ColaEnlazada.Cola;

public class frontEnd extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frontEnd.class.getName());
    private ArbolBusquedaBinaria<Integer> arbolInteger;

    public frontEnd() {
        initComponents();
        arbolInteger = new ArbolBusquedaBinaria<>();
        Integer[] insertInt= new Integer[] {
            28, 55, 70, 13, 33, 60, 90, 5, 20, 30, 38, 63, 80, 100, 2, 10, 18, 25, 35, 40, 65, 75, 95
        };
        
        for (Integer numero : insertInt) {
            arbolInteger.insert(numero);
        }        
        
        Cola<Nodo<Integer>> colaTemp = arbolInteger.inOrder();
        System.out.print("InOrden: ");
        while(!colaTemp.isEmpty()) {
            System.out.print(colaTemp.dequeue().getDato().dato);
            System.out.print(", ");
        }
        
        colaTemp = arbolInteger.preOrder();
        System.out.print("\nPreOrden: ");
        while(!colaTemp.isEmpty()) {
            System.out.print(colaTemp.dequeue().getDato().dato);
            System.out.print(", ");
        }
        
        colaTemp = arbolInteger.postOrder();
        System.out.print("\nPostOrden: ");
        while(!colaTemp.isEmpty()) {
            System.out.print(colaTemp.dequeue().getDato().dato);
            System.out.print(", ");
        }
        
        colaTemp = arbolInteger.levelOrder();
        System.out.print("\nLevelOrder: ");
        while(!colaTemp.isEmpty()) {
            System.out.print(colaTemp.dequeue().getDato().dato);
            System.out.print(", ");
        }
        
        Integer buscar = 100;
        System.out.println("\nCantidad de nodos del arbol: " + arbolInteger.size());
        System.out.println("Buscando (" + buscar + "): " + arbolInteger.search(buscar).dato);
        System.out.println("Nivel de (" + buscar + "): " + arbolInteger.depth(buscar));
        arbolInteger.removeNode(28);
        
        colaTemp = arbolInteger.levelOrder();
        System.out.print("\nLevelOrder: ");
        while(!colaTemp.isEmpty()) {
            System.out.print(colaTemp.dequeue().getDato().dato);
            System.out.print(", ");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new frontEnd().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
