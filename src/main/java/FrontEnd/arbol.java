package FrontEnd;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class arbol extends JPanel {

    private int width;
    private int height;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        width = getWidth();
        height = getHeight();
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, width, height / 4);
        g2d.setColor(Color.GRAY);
        g2d.drawRect(0, 0, width, height / 4);
        g2d.setColor(Color.BLACK);
        
        // Agregando texto (Nombre de cada pila A - B - C)
        Font fuente = new Font("Arial", Font.BOLD, 40);
        g2d.setFont(fuente);
        g2d.drawString("A", (((width / 3) / 2) * 1) - 14, ((height / 4) * 2) + 20);
        g2d.drawString("B", (((width / 3) / 2) * 3) - 14, ((height / 4) * 2) + 20);
        g2d.drawString("C", (((width / 3) / 2) * 5) - 14, ((height / 4) * 2) + 20);
    }
}