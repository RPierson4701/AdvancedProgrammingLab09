/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.*;
import javax.swing.*;


/**
 *
 * @author ra26pier
 */
public class VanishingLine extends Thread implements AnimatedLine {
    private Point p1, p2;
    private Color curColor;
    private JComponent container;
    private final int x;
    private final int DELAY_SLEEP = AnimatedLine.SLEEP_TIME;
    private final int DELAY_TIME = AnimatedLine.DELAY_TIME;
    private int screenSize;
    private boolean done;
    //private double speed;

    public VanishingLine(Point p1, Point p2, JComponent container) {

        this.p1 = p1;
        this.p2 = p2;
        curColor = new Color(0,0,0);
        this.container = container;
        this.screenSize = container.getHeight();
        this.x = 1;
        done = false;
        //this.speed = 1;
    }
    
    /**
     * 
     */
    @Override
    public void run(){
        try { 
                sleep(DELAY_SLEEP);
                //System.out.println("Sleep");
            }
        catch (InterruptedException e){
                //p1.translate(0, (int)speed);
                //speed += 0.3;
        }
        
        while (curColor.getBlue() <= 255) {
            
            try { 
                sleep(DELAY_TIME);
                //System.out.println("Sleep2");
            }
            catch (InterruptedException e){
                //p1.translate(0, (int)speed);
                //speed += 0.3;
            }
            container.repaint();
        }
        
        done = true;
    }

    /**
     * 
     * @param g 
     */
    public void paint(Graphics g) {
        g.setColor(curColor);
        g.drawLine(p1.x, p1.y, p2.x, p2.y);
        int curVal = curColor.getBlue();
        if (curVal == 255 || (curVal + x >= 255) ){
            curColor = new Color(255, 255, 255);
            done = true;
        }
        else {
        curColor = new Color(curVal + x, curVal + x, curVal + x);
        }
    }
    
    @Override
    public boolean done() {

    return done;
    }
}
