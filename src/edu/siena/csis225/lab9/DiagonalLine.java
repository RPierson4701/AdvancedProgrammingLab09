/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import static edu.siena.csis225.lab9.AnimatedLine.SLEEP_TIME;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import static java.lang.Thread.sleep;
import javax.swing.JComponent;

/**
 * This class creates a line meant to travel diagonally upward with time
 * @author Riley Pierson and Gavin Clark
 * @version Spring 2025
 */
public class DiagonalLine extends Thread implements AnimatedLine{
    private Point p1, p2;
    
    //These values are obtained from our interface
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    private final int DELAY_TIME = AnimatedLine.DELAY_TIME;
    
        // pixels to move each frame
    private double ySpeed;
    private JComponent container;
    private boolean done;
    
    /**
     * This method constructs a line that will travel diagonally
     * @param p1 Our first point
     * @param p2 Our second point
     * @param container Where our line will be stored
     */
    public DiagonalLine(Point p1, Point p2, JComponent container) {
        // our point
        this.p1 = p1;
        this.p2 = p2;
        // where the point is kept
        this.container = container;
        // whether the line has disappeared
        this.done = false;
        // The current Speed
        this.ySpeed = -1.0;
    }

    /**
     * This method redraws our line 
     * @param g Graphics component
     */
    @Override
    public void paint(Graphics g) {
        //These are alwaus black
        g.setColor(Color.BLACK);
        g.drawLine(p1.x, p1.y, p2.x, p2.y);
    }
    
    /**
     * This method runs an instance of DiagonalLine
     */
    @Override
    public void run() {
        //Sleep for a second before moving
            try {
                sleep(SLEEP_TIME);
            } catch (InterruptedException e) {
            }
        // the run method is what runs in this object's thread for the
        // time it is "alive"

        // this Line's life as a thread will continue as long as this
        // line is still located on the visible part of the screen
        
        while (p1.y > 0) {
            try {
                sleep(DELAY_TIME);
            } catch (InterruptedException e) {
            }
            // every 30 ms or so, we move the coordinates of the line diagonally
            // by a pixel
            p1.translate((int)ySpeed, (int)ySpeed);
            p2.translate((int)ySpeed, (int)ySpeed);
            ySpeed = ySpeed - 0.3;

            // if we want to see the ball move to its new position, we
            // need to schedule a paint event on this container
            container.repaint();
        }
        // When we exit the while loop, our line needs to vanish so this is true
        done = true;
    }
    
    /**
     * This gets the value of done
     * @return Return true if the line should disappear
     */
    @Override
    public boolean done(){
        return done;
    }
}
