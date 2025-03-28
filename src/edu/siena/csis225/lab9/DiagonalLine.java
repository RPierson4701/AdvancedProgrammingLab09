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
 *
 * @author ra26pier
 */
public class DiagonalLine extends Thread implements AnimatedLine{
    private Point p1, p2;
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    private final int DELAY_TIME = AnimatedLine.DELAY_TIME;
        // pixels to move each frame
    private double ySpeed;
    private JComponent container;
    private boolean done;
    

    public DiagonalLine(Point p1, Point p2, JComponent container) {

        this.p1 = p1;
        this.p2 = p2;
        this.container = container;
        this.done = false;
        this.ySpeed = -1.0;
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawLine(p1.x, p1.y, p2.x, p2.y);
    }
    
    @Override
    public void run() {
            try {
                sleep(SLEEP_TIME);
            } catch (InterruptedException e) {
            }
        // the run method is what runs in this object's thread for the
        // time it is "alive"

        // this FallingGravityBall's life as a thread will continue as long as this
        // ball is still located on the visible part of the screen
        while (p1.y > 0) {
            try {
                sleep(DELAY_TIME);
            } catch (InterruptedException e) {
            }
            // every 30 ms or so, we move the coordinates of the ball down
            // by a pixel
            p1.translate((int)ySpeed, (int)ySpeed);
            p2.translate((int)ySpeed, (int)ySpeed);
            ySpeed = ySpeed - 0.3;

            // if we want to see the ball move to its new position, we
            // need to schedule a paint event on this container
            container.repaint();
        }

        done = true;
    }
    
    @Override
    public boolean done(){
        return done;
    }
}
