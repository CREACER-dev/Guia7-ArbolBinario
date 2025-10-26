package FrontEnd;

import java.awt.Dimension;
import java.awt.Point;
import javax.swing.JPanel;

public class Board extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Board.class.getName());
    private ArbolBinario.ArbolBusquedaBinaria<Integer> arbolEntero;
    private ArbolBinario.ArbolBusquedaBinaria<String> arbolArreglo;
    private Front principal;

    public Board() {
        initComponents();
    }
    
    public Board(Front principal, ArbolBinario.ArbolBusquedaBinaria<Integer> arbolEntero, ArbolBinario.ArbolBusquedaBinaria<String> arbolArreglo) {
        initComponents();
        this.arbolEntero = arbolEntero;
        this.arbolArreglo = arbolArreglo;
        this.principal = principal;
    }

    public void graficarEntero() {
        ArbolPrint<Integer> printBoard = new ArbolPrint<>(arbolEntero);
        jPanel1.removeAll();
        jPanel1.add(printBoard);
        jPanel1.revalidate();
        jPanel1.repaint();
    }
    
    public void graficarArreglo() {
        ArbolPrint<String> printBoard = new ArbolPrint<>(arbolArreglo);
        jPanel1.add(printBoard);
        jPanel1.repaint();
    }
    
    public JPanel getJPanelPrincipal() {
        return jPanel1;
    }
    
    private void resize() {
        Point posBoard = this.getLocation();
        Dimension tamBoard = this.getSize();
        principal.setLocation(posBoard.x + 10, (posBoard.y + tamBoard.height));
        principal.toFront();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1000, 1000));
        setMinimumSize(new java.awt.Dimension(800, 600));
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentHidden(java.awt.event.ComponentEvent evt) {
                formComponentHidden(evt);
            }
            public void componentMoved(java.awt.event.ComponentEvent evt) {
                formComponentMoved(evt);
            }
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });

        jPanel1.setMaximumSize(new java.awt.Dimension(1000, 900));
        jPanel1.setMinimumSize(new java.awt.Dimension(800, 600));
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 600));
        jPanel1.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized
        // Cuando la ventana cambia de tamanio
        resize();
    }//GEN-LAST:event_formComponentResized

    private void formComponentMoved(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentMoved
        // Cuando la ventana se mueve
        resize();
    }//GEN-LAST:event_formComponentMoved

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        // Cuando la ventana se muestra
        principal.toFront();
    }//GEN-LAST:event_formComponentShown

    private void formComponentHidden(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentHidden
        // Cuando la ventana se oculta
    }//GEN-LAST:event_formComponentHidden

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

        java.awt.EventQueue.invokeLater(() -> new Board().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
