package FrontEnd;

import ArbolBinario.ArbolBusquedaBinaria;

public class Front extends javax.swing.JFrame {
    
    private ArbolBusquedaBinaria<Integer> arbolEnteroB;
    private ArbolBusquedaBinaria<String> arbolArrayB;
    private Arbol<Integer> arbolEnteroF;
    private Arbol<String> arbolArrayF;

    public Front() {
        initComponents();
        initMyComponents();
        imprimirArbolNiveles();
    }

    private void initMyComponents() {
        arbolEnteroB = new ArbolBusquedaBinaria<>();
        arbolArrayB = new ArbolBusquedaBinaria<>();
        arbolEnteroF = new Arbol<>();
        arbolArrayF = new Arbol<>();
        Integer[] insertInt = new Integer[]{
            28, 55, 70, 13, 33, 60, 90, 76, 5, 20, 30, 38, 63, 80, 100, 2, 10, 18, 25, 35, 40, 65, 75, 95, 1000, 1, 0
        };

        for (Integer numero : insertInt) {
            arbolEnteroB.insert(numero);
        }
    }
    
    private void imprimirArbolNiveles(){
        arbolEnteroF.setNivelArbol(arbolEnteroB.height());
        jDesktopPane1.add(arbolEnteroF);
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
        /* Set the Nimbus look and feel */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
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
