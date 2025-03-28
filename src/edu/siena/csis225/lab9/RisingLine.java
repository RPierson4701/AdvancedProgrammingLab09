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
 * This class creates a line that will rise with time.
 * @author Riley Pierson and Gavin Clark
 * @version Spring 2025
 */
public class RisingLine extends Thread implements AnimatedLine{
    //Our point coordinates
    private Point p1, p2;
    
    //Our variables aquired from AnimatedLine
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    private final int DELAY_TIME = AnimatedLine.DELAY_TIME;
        // pixels to move each frame
    //The speed our line moves
    private double ySpeed;
    //where our line is stored
    private JComponent container;
    //Whether our line should disappear
    private boolean done;
    

    /**
     * This method constructs a line that will rise
     * @param p1 our first point
     * @param p2 our second point
     * @param container where our point will be stored
     */
    public RisingLine(Point p1, Point p2, JComponent container) {
        //Our point coords
        this.p1 = p1;
        this.p2 = p2;
        //where our line is stored
        this.container = container;
        //Whether it is outside of view
        this.done = false;
        //speed our line will move
        this.ySpeed = -1.0;
    }

    /**
     * This method redraws our lines
     * @param g Graphics component to draw
     */
    @Override
    public void paint(Graphics g) {
        
        g.setColor(Color.BLACK);
        g.drawLine(p1.x, p1.y, p2.x, p2.y);
    }
    
    /**
     * This method runs an instance of the line
     */
    @Override
    public void run() {
        //Sleep for a second before rising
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
            // every 30 ms or so, we move the coordinates of the line up
            // by a pixel
            p1.translate(0, (int)ySpeed);
            p2.translate(0, (int)ySpeed);
            ySpeed = ySpeed - 0.3;

            // if we want to see the line move to its new position, we
            // need to schedule a paint event on this container
            container.repaint();
        }

        //Runs after our line is out of sight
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
