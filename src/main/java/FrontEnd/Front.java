package FrontEnd;

import ArbolBinario.ArbolBusquedaBinaria;
import ColaEnlazada.Cola;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Point;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import Common.*;

public class Front extends javax.swing.JFrame {

    private ArbolBusquedaBinaria<Integer> arbolEntero;
    private ArbolBusquedaBinaria<String> arbolArreglo;
    private String selectInteger;
    private String selectString;
    private String enGrafica = "";
    private Board board;

    public Front() {
        setUndecorated(true);
        initComponents();
        initMyComponents();
    }

    private void initMyComponents() {
        arbolEntero = new ArbolBusquedaBinaria<>();
        arbolArreglo = new ArbolBusquedaBinaria<>();
        setResizable(false);
        board = new Board(this, arbolEntero, arbolArreglo);
        Point posBoard = board.getLocation();
        Dimension tamBoard = board.getSize();
        setLocation(posBoard.x + 10, (posBoard.y + tamBoard.height));
        board.setVisible(true);
    }

    private void cambioCard(JPanel jPanel, String card) {
        CardLayout cardH = (CardLayout) jPanel.getLayout();
        cardH.show(jPanel, card);
    }

    private void validarEstado() {
        switch (enGrafica) {
            case "Integer":
                board.graficarEntero();
                break;
            case "String":
                board.graficarArreglo();
                break;
            default:
                break;
        }
    }

    private <T> String convertString(Cola<ArbolBinario.Nodo<T>> orden) {
        StringBuilder temp = new StringBuilder();
        while (!orden.isEmpty()) {
            ArbolBinario.Nodo<T> nodo = orden.dequeue().getDato();
            String dato = nodo.dato.toString();
            temp.append(dato);
            temp.append(", ");
        }
        temp.setLength(temp.length() - 2);
        return temp.toString();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jButtonGraficarInteger = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jComboBoxInteger = new javax.swing.JComboBox<>();
        jPanelCardInteger = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jButtonRunInteger = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jTextFieldInteger = new javax.swing.JTextField();
        jPanel16 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaInteger = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jButtonGraficarString = new javax.swing.JButton();
        jPanel19 = new javax.swing.JPanel();
        jComboBoxString = new javax.swing.JComboBox<>();
        jPanelCardString = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jButtonRunString = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jTextFieldString = new javax.swing.JTextField();
        jPanel14 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaString = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(600, 150));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Árbol Búsqueda Binaria", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Poppins", 1, 14))); // NOI18N

        jPanel2.setLayout(new java.awt.GridLayout(1, 0));

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Integer", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Poppins", 0, 12))); // NOI18N
        jPanel3.setLayout(new java.awt.GridLayout(0, 1));

        jPanel7.setLayout(new java.awt.BorderLayout());

        jButtonGraficarInteger.setText("Graficar");
        jButtonGraficarInteger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGraficarIntegerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonGraficarInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonGraficarInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel7.add(jPanel6, java.awt.BorderLayout.LINE_END);

        jComboBoxInteger.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Seleccionar",
            "Insertar dato",
            "Buscar dato",
            "Borrar dato",
            "Altura del árbol",
            "Nivel de un número",
            "Recorrer In-Orden",
            "Recorrer Pre-Orden",
            "Recorrer Post-Orden",
            "Recorrer Level-Orden"
        }));
        jComboBoxInteger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxIntegerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxInteger, 0, 176, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel7.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel7);

        jPanelCardInteger.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 288, Short.MAX_VALUE)
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanelCardInteger.add(jPanel20, "cardVacio");

        jPanel15.setLayout(new java.awt.BorderLayout());

        jButtonRunInteger.setText("Run");
        jButtonRunInteger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRunIntegerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addComponent(jButtonRunInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 94, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonRunInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel15.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jTextFieldInteger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldIntegerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextFieldInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextFieldInteger, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel15.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanelCardInteger.add(jPanel15, "runInteger");

        jTextAreaInteger.setFont(new java.awt.Font("Poppins", 1, 12)); // NOI18N
        jScrollPane1.setViewportView(jTextAreaInteger);
        jTextAreaInteger.setEditable(false);

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 276, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );

        jPanelCardInteger.add(jPanel16, "textAreaInteger");

        jPanel3.add(jPanelCardInteger);

        jPanel2.add(jPanel3);

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "String", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Poppins", 0, 12))); // NOI18N
        jPanel4.setLayout(new java.awt.GridLayout(0, 1));

        jPanel11.setLayout(new java.awt.BorderLayout());

        jButtonGraficarString.setText("Graficar");
        jButtonGraficarString.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGraficarStringActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonGraficarString, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonGraficarString, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel11.add(jPanel18, java.awt.BorderLayout.LINE_END);

        jComboBoxString.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Seleccionar",
            "Insertar dato",
            "Buscar dato",
            "Borrar dato",
            "Altura del árbol",
            "Nivel de un número",
            "Recorrer In-Orden",
            "Recorrer Pre-Orden",
            "Recorrer Post-Orden",
            "Recorrer Level-Orden"
        }));
        jComboBoxString.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxStringActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxString, 0, 176, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxString, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel11.add(jPanel19, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel11);

        jPanelCardString.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 288, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanelCardString.add(jPanel9, "cardVacio");

        jPanel13.setLayout(new java.awt.BorderLayout());

        jButtonRunString.setText("Run");
        jButtonRunString.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRunStringActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addComponent(jButtonRunString, javax.swing.GroupLayout.DEFAULT_SIZE, 94, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonRunString, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel13.add(jPanel17, java.awt.BorderLayout.LINE_END);

        jTextFieldString.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldStringActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextFieldString, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextFieldString, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel13.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanelCardString.add(jPanel13, "runString");

        jTextAreaString.setFont(new java.awt.Font("Poppins", 1, 12)); // NOI18N
        jScrollPane2.setViewportView(jTextAreaString);
        jTextAreaString.setEditable(false);

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 276, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanelCardString.add(jPanel14, "texAreaString");

        jPanel4.add(jPanelCardString);

        jPanel2.add(jPanel4);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 597, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 107, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBoxIntegerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxIntegerActionPerformed
        selectInteger = (String) jComboBoxInteger.getSelectedItem();
        switch (selectInteger) {
            case "Insertar dato":
                cambioCard(jPanelCardInteger, "runInteger");
                break;
            case "Buscar dato":
                cambioCard(jPanelCardInteger, "runInteger");
                break;
            case "Borrar dato":
                cambioCard(jPanelCardInteger, "runInteger");
                break;
            case "Altura del árbol":
                try {
                    int altura = arbolEntero.height();
                    jTextAreaInteger.setText("Altura del arbol: " + altura);
                    cambioCard(jPanelCardInteger, "textAreaInteger");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardInteger, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Nivel de un número":
                cambioCard(jPanelCardInteger, "runInteger");
                break;
            case "Recorrer In-Orden":
                try {
                    String orden = convertString(arbolEntero.inOrder());
                    jTextAreaInteger.setText(orden);
                    cambioCard(jPanelCardInteger, "textAreaInteger");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardInteger, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Recorrer Pre-Orden":
                try {
                    String orden = convertString(arbolEntero.preOrder());
                    jTextAreaInteger.setText(orden);
                    cambioCard(jPanelCardInteger, "textAreaInteger");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardInteger, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Recorrer Post-Orden":
                try {
                    String orden = convertString(arbolEntero.postOrder());
                    jTextAreaInteger.setText(orden);
                    cambioCard(jPanelCardInteger, "textAreaInteger");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardInteger, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Recorrer Level-Orden":
                try {
                    String orden = convertString(arbolEntero.levelOrder());
                    jTextAreaInteger.setText(orden);
                    cambioCard(jPanelCardInteger, "textAreaInteger");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardInteger, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            default:
                cambioCard(jPanelCardInteger, "cardVacio");
                break;
        }
    }//GEN-LAST:event_jComboBoxIntegerActionPerformed

    private void jButtonGraficarIntegerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGraficarIntegerActionPerformed
        if (!arbolEntero.isEmpty()) {
            enGrafica = "Integer";
            jButtonGraficarInteger.setEnabled(false);
            jButtonGraficarString.setEnabled(true);
            board.graficarEntero();
        } else {
            JOptionPane.showMessageDialog(
                    board.getJPanelPrincipal(),
                    "No se puede graficar, el árbol está vacío",
                    "Alerta",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }//GEN-LAST:event_jButtonGraficarIntegerActionPerformed

    private void jTextFieldIntegerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldIntegerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldIntegerActionPerformed

    private void jButtonRunIntegerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRunIntegerActionPerformed
        String temp = jTextFieldInteger.getText();
        if (!Validar.validarEntero(board.getJPanelPrincipal(), temp)) {
            return;
        }
        try {
            switch (selectInteger) {
                case "Insertar dato":
                    if (!arbolEntero.isEmpty() && arbolEntero.search(Integer.parseInt(temp)) != null) {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El dato ya existe en el arbol (" + temp + ").", "Alerta!!", JOptionPane.WARNING_MESSAGE);
                        break;
                    }
                    arbolEntero.insert(Integer.parseInt(temp));
                    validarEstado();
                    break;
                case "Buscar dato":
                    if (arbolEntero.search(Integer.parseInt(temp)) != null) {
                        ArbolBinario.Nodo<Integer> nodoEncontrado = arbolEntero.search(Integer.parseInt(temp));
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato encontrado!", "Alerta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato no encontrado en el arbol (" + temp + ")", "Alerta", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case "Borrar dato":
                    if (arbolEntero.search(Integer.parseInt(temp)) != null) {
                        arbolEntero.removeNode(Integer.parseInt(temp));
                        validarEstado();
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Se eliminó el valor " + temp, "Alerta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato no encontrado en el arbol (" + temp + ")", "Alerta", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case "Nivel de un número":
                    if (arbolEntero.search(Integer.parseInt(temp)) != null) {
                        int nivel = arbolEntero.depth(Integer.parseInt(temp));
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El nivel de " + temp + " es " + nivel, "Alerta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato no encontrado en el arbol (" + temp + ")", "Alerta", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
            }
        } catch (java.lang.RuntimeException ex) {
            JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
        }
        jTextFieldInteger.setText("");
    }//GEN-LAST:event_jButtonRunIntegerActionPerformed

    private void jComboBoxStringActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxStringActionPerformed
        selectString = (String) jComboBoxString.getSelectedItem();
        switch (selectString) {
            case "Insertar dato":
                cambioCard(jPanelCardString, "runString");
                break;
            case "Buscar dato":
                cambioCard(jPanelCardString, "runString");
                break;
            case "Borrar dato":
                cambioCard(jPanelCardString, "runString");
                break;
            case "Altura del árbol":
                try {
                    int altura = arbolArreglo.height();
                    jTextAreaString.setText("Altura del arbol: " + altura);
                    cambioCard(jPanelCardString, "texAreaString");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardString, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Nivel de un número":
                cambioCard(jPanelCardString, "runString");
                break;
            case "Recorrer In-Orden":
                try {
                    String orden = convertString(arbolArreglo.inOrder());
                    jTextAreaString.setText(orden);
                    cambioCard(jPanelCardString, "texAreaString");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardString, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Recorrer Pre-Orden":
                try {
                    String orden = convertString(arbolArreglo.preOrder());
                    jTextAreaString.setText(orden);
                    cambioCard(jPanelCardString, "texAreaString");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardString, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Recorrer Post-Orden":
                try {
                    String orden = convertString(arbolArreglo.postOrder());
                    jTextAreaString.setText(orden);
                    cambioCard(jPanelCardString, "texAreaString");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardString, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            case "Recorrer Level-Orden":
                try {
                    String orden = convertString(arbolArreglo.levelOrder());
                    jTextAreaString.setText(orden);
                    cambioCard(jPanelCardString, "texAreaString");
                } catch (java.lang.RuntimeException ex) {
                    cambioCard(jPanelCardString, "cardVacio");
                    JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
                }
                break;
            default:
                cambioCard(jPanelCardString, "cardVacio");
                break;
        }
    }//GEN-LAST:event_jComboBoxStringActionPerformed

    private void jButtonGraficarStringActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGraficarStringActionPerformed
        if (!arbolArreglo.isEmpty()) {
            enGrafica = "String";
            jButtonGraficarString.setEnabled(false);
            jButtonGraficarInteger.setEnabled(true);
            board.graficarArreglo();
        } else {
            JOptionPane.showMessageDialog(
                    board.getJPanelPrincipal(),
                    "No se puede graficar, el árbol está vacío",
                    "Alerta",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }//GEN-LAST:event_jButtonGraficarStringActionPerformed

    private void jTextFieldStringActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldStringActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldStringActionPerformed

    private void jButtonRunStringActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRunStringActionPerformed
        char temp = jTextFieldString.getText().charAt(0);
        if (!Validar.validarString(board.getJPanelPrincipal(), temp)) {
            return;
        }
        String aux = Character.toString(temp);
        try {
            switch (selectString) {
                case "Insertar dato":
                    if (!arbolArreglo.isEmpty() && arbolArreglo.search(aux) != null) {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El dato ya existe en el arbol (" + temp + ").", "Alerta!!", JOptionPane.WARNING_MESSAGE);
                        break;
                    }
                    arbolArreglo.insertLevelOrder(aux);
                    validarEstado();
                    break;
                case "Buscar dato":
                    if (arbolArreglo.search(aux) != null) {
                        ArbolBinario.Nodo<String> nodoEncontrado = arbolArreglo.search(aux);
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato encontrado!", "Alerta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato no encontrado en el arbol (" + temp + ")", "Alerta", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case "Borrar dato":
                    if (arbolArreglo.search(aux) != null) {
                        arbolArreglo.removeNode(aux);
                        validarEstado();
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Se eliminó el valor " + temp, "Alerta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato no encontrado en el arbol (" + temp + ")", "Alerta", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case "Nivel de un número":
                    if (arbolArreglo.search(aux) != null) {
                        int nivel = arbolArreglo.depth(aux);
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El nivel de " + temp + " es " + nivel, "Alerta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "Dato no encontrado en el arbol (" + temp + ")", "Alerta", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
            }
        } catch (java.lang.RuntimeException ex) {
            JOptionPane.showMessageDialog(board.getJPanelPrincipal(), "El arbol se encuentra vacío", "Alerta", JOptionPane.WARNING_MESSAGE);
        }
        jTextFieldString.setText("");
    }//GEN-LAST:event_jButtonRunStringActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Front().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonGraficarInteger;
    private javax.swing.JButton jButtonGraficarString;
    private javax.swing.JButton jButtonRunInteger;
    private javax.swing.JButton jButtonRunString;
    private javax.swing.JComboBox<String> jComboBoxInteger;
    private javax.swing.JComboBox<String> jComboBoxString;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel jPanelCardInteger;
    private javax.swing.JPanel jPanelCardString;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextAreaInteger;
    private javax.swing.JTextArea jTextAreaString;
    private javax.swing.JTextField jTextFieldInteger;
    private javax.swing.JTextField jTextFieldString;
    // End of variables declaration//GEN-END:variables
}
