package edu.siena.csis225.lab9;
 
import java.awt.*;
import javax.swing.JComponent;
/**
 * Starter for a Falling Line.  CSIS-225 Lab 8.
 * 
 * @author Jim Teresco (starter code)
 * @author Riley Pierson and Gavin Clark
 * @version Spring 2025
 */
public class FallingLine extends Thread implements AnimatedLine {

    //Our points
    private Point p1, p2;
    
    //Our inhereted values from AnimatedLine
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    private final int DELAY_TIME = AnimatedLine.DELAY_TIME;
        // pixels to move each frame
    //Our current speed
    private double ySpeed;
    //Where the line will be stored
    private JComponent container;
    //Where is the bottom of our screen
    private int screenSize;
    //Whether our line should be deleted
    private boolean done;
    

    /**
     * This method constructs a line that will fall.
     * @param p1 Our first point
     * @param p2 Our second point
     * @param container Our place to store the point
     */
    public FallingLine(Point p1, Point p2, JComponent container) {
        //Our points
        this.p1 = p1;
        this.p2 = p2;
        //Where our line will be stored
        this.container = container;
        //How big is our screen
        this.screenSize = container.getHeight();
        //Can we see our line
        this.done = false;
        //Our current speed
        this.ySpeed = 1.0;
    }

    /**
     * This method creates the line
     * @param g The graphics component
     */
    public void paint(Graphics g) {
        //Our line will be black
        g.setColor(Color.BLACK);
        g.drawLine(p1.x, p1.y, p2.x, p2.y);
    }
    
    /**
     * This method runs an instance of a falling line
     */
    @Override
    public void run() {
        //We sleep for a second
            try {
                sleep(SLEEP_TIME);
            } catch (InterruptedException e) {
            }
        // the run method is what runs in this object's thread for the
        // time it is "alive"

        // this Line's life as a thread will continue as long as this
        // line is still located on the visible part of the screen
        while (p1.y < screenSize) {
            try {
                sleep(DELAY_TIME);
            } catch (InterruptedException e) {
            }
            // every 30 ms or so, we move the coordinates of the line down
            // by a pixel
            p1.translate(0, (int)ySpeed);
            p2.translate(0, (int)ySpeed);
            ySpeed += 0.3;

            // if we want to see the ball move to its new position, we
            // need to schedule a paint event on this container
            container.repaint();
        }

        //When our line is out of view
        done = true;
    }
    
    /**
     * This method determines whether a line should be removed.
     * @return True if the line should be removed
     */
    @Override
    public boolean done(){
        return done;
    }

}