package loginandsignup;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;


/**
 *
 * @author najwan mursyidan
 */


public class Menu9 extends JPanel {

    public Menu9() {
        initComponents();
        setOpaque(false);
        // Opsional: Tetapkan ukuran default agar terlihat saat diuji
        setPreferredSize(new java.awt.Dimension(210, 125));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setPreferredSize(new java.awt.Dimension(210, 125));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 117, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
    
    @Override
    protected void paintComponent(Graphics grphcs) {
        int width = getWidth();
        int height = getHeight();

        if (width > 0 && height > 0) {
    Graphics2D g2 = (Graphics2D) grphcs;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    // Gradasi dari kiri (#e81cff) ke kanan (#40c9ff)
    GradientPaint g = new GradientPaint(
        0, 0, Color.decode("#84ffc9"),
        width, 0, Color.decode("#eca0ff")      
    );
    g2.setPaint(g);
    g2.fillRoundRect(0, 0, width, height, 20, 20);
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}