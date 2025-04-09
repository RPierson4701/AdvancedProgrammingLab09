/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import javax.swing.JComponent;

public class ParallelLine extends Thread implements AnimatedLine {
    private Point p1, p2;
    private Point parallelP1;
    private Point parallelP2;
    private JComponent container;
    private boolean done;

    private static final int OFFSET_DIST = 10; // pixels

    public ParallelLine(Point p1, Point p2, JComponent container) {
        this.p1 = p1;
        this.p2 = p2;
        this.container = container;
        this.done = false;

        genOffset();
    }

    private void genOffset() {
        // Direction vector of the line
        double distX = p2.x - p1.x;
        double distY = p2.y - p1.y;
        double length = Math.sqrt(distX * distX + distY * distY);

        // Unit perpendicular vector (rotate 90 degrees)
        double offsetX = -distY / length * OFFSET_DIST;
        double offsetY = distX / length * OFFSET_DIST;

        parallelP1 = new Point((int)(p1.x + offsetX), (int)(p1.y + offsetY));
        parallelP2 = new Point((int)(p2.x + offsetX), (int)(p2.y + offsetY));
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);  // original line
        g.drawLine(p1.x, p1.y, p2.x, p2.y);

        g.setColor(Color.RED);  // parallel line
        g.drawLine(parallelP1.x, parallelP1.y, parallelP2.x, parallelP2.y);
    }

    @Override
    public void run() {
        try {
            Thread.sleep(SLEEP_TIME);
        } catch (InterruptedException e) {}

        done = true;
        container.repaint();  // remove line after it's done
    }

    @Override
    public boolean done() {
        return done;
    }
}