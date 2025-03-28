/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.siena.csis225.lab9;

import java.awt.Graphics;

/**
 *
 * @author ra26pier
 */
 interface AnimatedLine{
    public static final int SLEEP_TIME = 1000;
    public static final int DELAY_TIME = 33;
    public abstract boolean done();
    public abstract void paint(Graphics g);
}
