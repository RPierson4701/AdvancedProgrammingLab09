package edu.siena.csis225.lab9;
 
import java.awt.*;
import javax.swing.JComponent;
/**
 * Starter for a Falling Line.  CSIS-225 Lab 8.
 * 
 * @author Jim Teresco (starter code)
 * @version Spring 2025
 */
public class FallingLine extends Thread implements AnimatedLine {

    private Point p1, p2;
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    private final int DELAY_TIME = AnimatedLine.DELAY_TIME;
        // pixels to move each frame
    private double ySpeed;
    private JComponent container;
    private int screenSize;
    private boolean done;
    

    public FallingLine(Point p1, Point p2, JComponent container) {

        this.p1 = p1;
        this.p2 = p2;
        this.container = container;
        this.screenSize = container.getHeight();
        this.done = false;
        this.ySpeed = 1.0;
    }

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
        while (p1.y < screenSize) {
            try {
                sleep(DELAY_TIME);
            } catch (InterruptedException e) {
            }
            // every 30 ms or so, we move the coordinates of the ball down
            // by a pixel
            p1.translate(0, (int)ySpeed);
            p2.translate(0, (int)ySpeed);
            ySpeed += 0.3;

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