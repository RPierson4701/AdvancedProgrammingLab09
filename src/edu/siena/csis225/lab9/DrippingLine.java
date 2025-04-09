/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import javax.swing.JComponent;

public class DrippingLine extends Thread implements AnimatedLine {

    private Point p1, p2;
    private Point midpoint;
    private JComponent container;
    private boolean done;
    private int panelHeight;

    public DrippingLine(Point p1, Point p2, JComponent container) {
        this.p1 = p1;
        this.p2 = p2;
        this.container = container;
        this.done = false;

        // Compute midpoint
        int midPX = (p1.x + p2.x) / 2;
        int midPY = (p1.y + p2.y) / 2;
        this.midpoint = new Point(midPX, midPY);

        // Get the height of the panel (destination for the drip)
        this.panelHeight = container.getHeight();
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        // Draw the original segment
        g.drawLine(p1.x, p1.y, p2.x, p2.y);

        // Draw the drip
        g.drawLine(midpoint.x, midpoint.y, midpoint.x, panelHeight);
    }

    @Override
    public void run() {
        try {
            Thread.sleep(SLEEP_TIME);
        } catch (InterruptedException e) {
        }

        done = true;
        container.repaint();
    }

    @Override
    public boolean done() {
        return done;
    }
}
