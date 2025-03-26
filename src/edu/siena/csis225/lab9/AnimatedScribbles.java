package edu.siena.csis225.lab9;
 
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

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
	private ArrayList<VanishingLine> lines = new ArrayList<>();

	// previous mouse point for the next line to draw
	private Point lastMouse;

	private JPanel panel;

	// this method is called by the paintComponent method of
	// the anonymous extension of JPanel, to keep that method
	// from getting too long
	protected void redraw(Graphics g) {

		// draw all of the lines in the list
		for (VanishingLine l : lines) {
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
                                    VanishingLine b = lines.get(i);
                                    if (b.done()) {
                                            lines.remove(i);
                                    } else {
                                            b.paint(g);
                                            i++;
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
	}

	@Override
	public void mouseDragged(MouseEvent e) {
                VanishingLine vl = new VanishingLine(lastMouse, e.getPoint(), panel);
		lines.add(vl);
		lastMouse = e.getPoint();
                
                vl.start();
		panel.repaint();
	}

	public static void main(String args[]) {

		javax.swing.SwingUtilities.invokeLater(new AnimatedScribbles());
	}
}
