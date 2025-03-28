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
 * @author (completed by)
 * @version Spring 2025
 */

public class AnimatedScribbles extends MouseAdapter implements Runnable {

	// a list of pairs of points to keep track of the start and end coordinates
	// where we need to draw lines
	private ArrayList<AnimatedLine> lines = new ArrayList<>();
        private ArrayList<AnimatedLine> falling = new ArrayList<>();
        private ArrayList<AnimatedLine> rising = new ArrayList<>();
        private ArrayList<AnimatedLine> diag = new ArrayList<>();
        
        private boolean newMouse;
        private boolean lineMouse;
        private boolean fallingMouse;
        private boolean risingMouse;
        private boolean diagMouse;

	// previous mouse point for the next line to draw
	private Point lastMouse;

	private JPanel panel;

	// this method is called by the paintComponent method of
	// the anonymous extension of JPanel, to keep that method
	// from getting too long
	protected void redraw(Graphics g) {

		// draw all of the lines in the list
		for (AnimatedLine l : lines) {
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
                            // redraw each ball at its current position,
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

		lastMouse = e.getPoint();
                newMouse = true;
	}

	@Override
	public void mouseDragged(MouseEvent e) {
            if (newMouse){
                lineMouse = false;
                fallingMouse = false;
                risingMouse = false;
                diagMouse = false;
                Random r = new Random();
                int num = r.nextInt(0,4);
                if (num == 0){
                    FallingLine vl = new FallingLine(lastMouse, e.getPoint(), panel);
                    falling.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    fallingMouse = true;

                    vl.start();
                }
                else if (num == 1){
                    VanishingLine vl = new VanishingLine(lastMouse, e.getPoint(), panel);
                    lines.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    lineMouse = true;

                    vl.start();
                }
                else if (num == 2){
                    RisingLine vl = new RisingLine(lastMouse, e.getPoint(), panel);
                    rising.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    risingMouse = true;

                    vl.start();
                }
                else if (num == 3){
                    DiagonalLine vl = new DiagonalLine(lastMouse, e.getPoint(), panel);
                    diag.add(vl);
                    lastMouse = e.getPoint();
                    newMouse = false;
                    diagMouse = true;

                    vl.start();
                }
            }
            else if (fallingMouse){
                FallingLine vl = new FallingLine(lastMouse, e.getPoint(), panel);
                falling.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                fallingMouse = true;

                vl.start();
            }
            else if (lineMouse){
                VanishingLine vl = new VanishingLine(lastMouse, e.getPoint(), panel);
                lines.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                lineMouse = true;

                vl.start();
            }
            else if (risingMouse){
                RisingLine vl = new RisingLine(lastMouse, e.getPoint(), panel);
                rising.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                risingMouse = true;

                vl.start();                
            }
            else if (diagMouse){
                DiagonalLine vl = new DiagonalLine(lastMouse, e.getPoint(), panel);
                diag.add(vl);
                lastMouse = e.getPoint();
                newMouse = false;
                diagMouse = true;

                vl.start();                
            }
            else {
                System.out.println("We have issues :(");
            }
            
            
            panel.repaint();
	}

	public static void main(String args[]) {

		javax.swing.SwingUtilities.invokeLater(new AnimatedScribbles());
	}
}
