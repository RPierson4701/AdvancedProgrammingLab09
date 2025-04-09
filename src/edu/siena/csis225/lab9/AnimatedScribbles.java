package edu.siena.csis225.lab9;
 
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import java.util.Random;

/**
 * This program draws a series of "Scribbles". When the mouse is pressed
 * then dragged, a series of lines are drawn from the previous to the
 * the current mouse location.
 * 
 * @author Jim Teresco
 * @author Ira Goldstein (modifications)
 * @author Riley Pierson
 * @author Gavin Clark
 * @version Spring 2025
 */

public class AnimatedScribbles extends MouseAdapter implements Runnable {

	// a list of pairs of points to keep track of the start and end coordinates
	// where we need to draw lines
        //We kept our lines in separate arraylists
	private ArrayList<AnimatedLine> lines = new ArrayList<>();
        private ArrayList<AnimatedLine> falling = new ArrayList<>();
        private ArrayList<AnimatedLine> rising = new ArrayList<>();
        private ArrayList<AnimatedLine> diag = new ArrayList<>();
        private ArrayList<AnimatedLine> exploding = new ArrayList<>();
        private ArrayList<AnimatedLine> parallel = new ArrayList<>();
        private ArrayList<AnimatedLine> dripping = new ArrayList<>();
        
        //These booleans tell us which code to run later depending on the line type of interest
        private boolean newMouse;
        private boolean lineMouse;
        private boolean fallingMouse;
        private boolean risingMouse;
        private boolean diagMouse;
        private boolean explodingMouse;
        private boolean parallelMouse;
        private boolean drippingMouse;

	// previous mouse point for the next line to draw
	private Point lastMouse;

	private JPanel panel;

	// this method is called by the paintComponent method of
	// the anonymous extension of JPanel, to keep that method
	// from getting too long
	protected void redraw(Graphics g) {

		// draw all of the lines in each list
		for (AnimatedLine l : lines) {
                    l.paint(g);
		}
                for (AnimatedLine l: diag){
                    l.paint(g);
                }
                for (AnimatedLine l: falling){
                    l.paint(g);
                }
                for (AnimatedLine l: rising){
                    l.paint(g);
                }
                for (AnimatedLine l: exploding){
                    l.paint(g);
                }
                for (AnimatedLine l: parallel) {
                    l.paint(g);
                }
                for (AnimatedLine l : dripping) {
                    l.paint(g);
                }
               
	}

	/**
	 * The run method to set up the graphical user interface
	 */
	@Override
	public void run() {

		JFrame.setDefaultLookAndFeelDecorated(true);
		JFrame frame = new JFrame("AnimatedScribbles");
		frame.setPreferredSize(new Dimension(800, 800));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// JPanel with a paintComponent method
		panel = new JPanel() {
                    @Override
                    public void paintComponent(Graphics g) {

                            // first, we should call the paintComponent method we are
                            // overriding in JPanel
                            super.paintComponent(g);
                            // redraw each line at its current position,
                            // remove the ones that are done along the way
                            int i = 0;
                            while (i < lines.size()) {
                                    AnimatedLine b = lines.get(i);
                                    if (b.done()) {
                                            lines.remove(i);
                                    } else {
                                            b.paint(g);
                                            i++;
                                    }
                            }
                            // redraw each line at its current position,
                            // remove the ones that are done along the way                            
                            int j = 0;
                            while (j < falling.size()) {
                                    AnimatedLine b = falling.get(j);
                                    if (b.done()) {
                                            falling.remove(j);
                                    } else {
                                            b.paint(g);
                                            j++;
                                    }
                            }
                            // redraw each line at its current position,
                            // remove the ones that are done along the way
                            int k = 0;
                            while (k < rising.size()) {
                                    AnimatedLine b = rising.get(k);
                                    if (b.done()) {
                                            rising.remove(k);
                                    } else {
                                            b.paint(g);
                                            k++;
                                    }
                            }
                            // redraw each line at its current position,
                            // remove the ones that are done along the way
                            int l = 0;
                            while (l < diag.size()) {
                                    AnimatedLine b = diag.get(l);
                                    if (b.done()) {
                                            diag.remove(l);
                                    } else {
                                            b.paint(g);
                                            l++;
                                    }
                            }
                            int m = 0;
                            while (m < exploding.size()) {
                                AnimatedLine b = exploding.get(m);
                                if (b.done()) {
                                    exploding.remove(m);
                                } else {
                                    b.paint(g);
                                    m++;
                                }
                            }
                            int n = 0;
                            while (n < parallel.size()) {
                                AnimatedLine b = parallel.get(n);
                                if (b.done()) {
                                    parallel.remove(n);
                                } else {
                                    b.paint(g);
                                    n++;
                                }
                            }
                            int o = 0;
                            while (o < dripping.size()) {
                                AnimatedLine b = dripping.get(o);
                                if (b.done()) {
                                    dripping.remove(o);
                                } else {
                                    b.paint(g);
                                    o++;
                                }
                            }
                            // redraw our graphics items
                            redraw(g);
                        }
                    };
		frame.add(panel);
		panel.addMouseListener(this);
		panel.addMouseMotionListener(this);

		// display the window we've created
		frame.pack();
		frame.setVisible(true);
	}

	@Override
	public void mousePressed(MouseEvent e) {
                //Get the pressed point
		lastMouse = e.getPoint();
                //This is a new line
                newMouse = true;
	}

	@Override
	public void mouseDragged(MouseEvent e) {
            // If it is a new line, we will pick which type of line randomly
            if (newMouse){
                //We have not set the line type, make these false for now
                lineMouse = false;
                fallingMouse = false;
                risingMouse = false;
                diagMouse = false;
                explodingMouse = false;
                
                //Generating our random value
                Random r = new Random();
                int num = r.nextInt(0,7);
                
                //The value equates to a type of line
                if (num == 0){
                    
                    //Falling line scenario
                    FallingLine vl = new FallingLine(lastMouse, e.getPoint(), panel);
                    falling.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    fallingMouse = true;

                    vl.start();
                }
                else if (num == 1){
                    
                    //VanishingLine scenario
                    VanishingLine vl = new VanishingLine(lastMouse, e.getPoint(), panel);
                    lines.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    lineMouse = true;

                    vl.start();
                }
                else if (num == 2){
                    
                    //RisingLine scenario
                    RisingLine vl = new RisingLine(lastMouse, e.getPoint(), panel);
                    rising.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    risingMouse = true;

                    vl.start();
                }
                else if (num == 3){
                    //DiagonalLine Scenario
                    DiagonalLine vl = new DiagonalLine(lastMouse, e.getPoint(), panel);
                    diag.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    diagMouse = true;

                    vl.start();
                }
                else if (num == 4){
                    // ExplodingLine scenario
                    ExplodingLine vl = new ExplodingLine(lastMouse, e.getPoint(), panel);
                    exploding.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    explodingMouse = true;
                    vl.start();
                }
                else if (num == 5) {
                    // ParallelLine scenario
                    ParallelLine vl = new ParallelLine(lastMouse, e.getPoint(), panel);
                    parallel.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    parallelMouse = true;

                    vl.start();
                }
                else if (num == 6) {
                    // DrippingLine scenario
                    DrippingLine vl = new DrippingLine(lastMouse, e.getPoint(), panel);
                    dripping.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    drippingMouse = true;

                    vl.start();
                }
            }
            
            //These else if statements run if it is not a new line, we have selected true for one of these booleans for the appropriate type of line to add
            else if (fallingMouse){
                //FallingLine Scenario
                FallingLine vl = new FallingLine(lastMouse, e.getPoint(), panel);
                falling.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                fallingMouse = true;

                vl.start();
            }
            else if (lineMouse){
                //VanishingLine Scenario
                VanishingLine vl = new VanishingLine(lastMouse, e.getPoint(), panel);
                lines.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                lineMouse = true;

                vl.start();
            }
            else if (risingMouse){
                //RisingLine Scenario
                RisingLine vl = new RisingLine(lastMouse, e.getPoint(), panel);
                rising.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                risingMouse = true;

                vl.start();                
            }
            else if (diagMouse){
                //DiagonalLine Scenario                
                DiagonalLine vl = new DiagonalLine(lastMouse, e.getPoint(), panel);
                diag.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                diagMouse = true;

                vl.start();                
            }
            else if (explodingMouse){
                // ExplodingLine Scenario
                ExplodingLine vl = new ExplodingLine(lastMouse, e.getPoint(), panel);
                exploding.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                explodingMouse = true;

                vl.start();                
            }
            else if (parallelMouse) {
                ParallelLine vl = new ParallelLine(lastMouse, e.getPoint(), panel);
                parallel.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                parallelMouse = true;

                vl.start();
            }
            else if (drippingMouse) {
                DrippingLine vl = new DrippingLine(lastMouse, e.getPoint(), panel);
                dripping.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                drippingMouse = true;

                vl.start();
            }
            else {
                //We should not reach this statement
                System.out.println("We have issues :(");
            }
            
            
            panel.repaint();
	}

	public static void main(String args[]) {

		javax.swing.SwingUtilities.invokeLater(new AnimatedScribbles());
	}
}
