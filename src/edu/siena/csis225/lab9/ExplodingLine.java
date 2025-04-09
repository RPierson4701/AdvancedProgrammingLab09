/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import javax.swing.JComponent;

/**
 * Creates an "exploding line", which creates a small red dot over the drawn line segments,
 * giving an explosion effect over the line.
 * 
 * @author Gavin Clark and Riley Pierson
 * @version Spring 2025
 */
public class ExplodingLine extends Thread implements AnimatedLine{
    private Point p1, p2;
    
    //These values are obtained from our interface
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    //Duration of explosion in ms
    private final int EXPLOSION_TIME = 100;
    
    private JComponent container;
    private boolean done;
    private boolean explosion;
    
    /**
     * This method constructs a line that will travel diagonally
     * @param p1 Our first point
     * @param p2 Our second point
     * @param container Where our line will be stored
     */
    public ExplodingLine(Point p1, Point p2, JComponent container) {
        // our point
        this.p1 = p1;
        this.p2 = p2;
        // where the point is kept
        this.container = container;
        // whether the line has disappeared
        this.done = false;
        this.explosion = false;
    }
    
    /**
     * This method redraws our line 
     * @param g Graphics component
     */
    @Override
    public void paint(Graphics g) {
        //These are alwaus black
        if(explosion){
        
            int midPointX = (p1.x + p2.x) / 2;
            int midPointY = (p1.y + p2.y) / 2;
        
            double distX = p2.x - p1.x;
            double distY = p2.y - p1.y;
        
            int diameter = (int) Math.round(Math.sqrt(distX * distX + distY * distY));
            int radius = diameter / 2;
        
            g.setColor(Color.RED);
            g.fillOval(midPointX - radius, midPointY - radius, diameter, diameter);
    }
        else if(!done){
            g.setColor(Color.BLACK);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
    
    /**
     * This method runs an instance of a falling line
     */
    @Override
    public void run() {
        try {
            sleep(DELAY_SLEEP);  // Pause for 1 second
        } catch (InterruptedException e) {
            return;
        }

        explosion = true;
        container.repaint();

        try {
            sleep(EXPLOSION_TIME);  // Show explosion for a brief moment
        } catch (InterruptedException e) {
            return;
        }

        explosion = false;
        done = true;
        container.repaint();  // Force one last repaint to remove line
    }

    @Override
    public boolean done() {
        return done;
    }
}
