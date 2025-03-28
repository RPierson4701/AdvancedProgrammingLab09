/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import java.awt.Graphics;

/**
 * This interface helps to standardize the line making process
 * @author Riley Pierson and Gavin Clark
 * @version Spring 2025
 */
 interface AnimatedLine{
    /**
     * SLEEP_TIME is the time before our program starts. One second.
     */
    public static final int SLEEP_TIME = 1000;
    /**
     * DELAY_TIME is the time before our program reruns.
     */    
    public static final int DELAY_TIME = 33;
    
    /**
     * This program determines whether a line has completed its job.
     * @return Returns true if the line has completed.
     */
    public abstract boolean done();
    
    /**
     * This method repaints a line as needed.
     * @param g The graphics we are using.
     */
    public abstract void paint(Graphics g);
}
