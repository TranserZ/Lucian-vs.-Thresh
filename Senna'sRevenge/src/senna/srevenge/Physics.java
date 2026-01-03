/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package senna.srevenge;

import java.awt.Font;
import javax.swing.ImageIcon;

/**
 *
 * @author mingjo20
 */
public interface Physics {
    public static final int WIDE = 2000;
    public static final int HIGH = 1000;
    
    public static final int MAXhealth = 500;
    public static final int MAXmana = 300;
    
    public static final Font timerfont = new Font("Arial",  Font.BOLD, 60);
    public static final Font plain = new Font("Arial", Font.PLAIN, 20);
    
    public static enum State {INTRO, PLAY, EXIT};
    
    public static final Font titlefont = new Font("Times New Roman",  Font.BOLD, 60);
    
    public static final ImageIcon[] animate = 
    {
        new ImageIcon("Movement1.png"), new ImageIcon("Movement2.png"), new ImageIcon("Movement3.png"), new ImageIcon("Movement4.png"), new ImageIcon("Movement5.png"), new ImageIcon("Movement6.png"), new ImageIcon("Movement7.png"), new ImageIcon("Movement8.png"), new ImageIcon("Movement9.png"), new ImageIcon("Movement10.png"), new ImageIcon("Movement1-1.png"), new ImageIcon("Movement2-1.png"), new ImageIcon("Movement3-1.png"), new ImageIcon("Movement4-1.png"), new ImageIcon("Movement5-1.png"), new ImageIcon("Movement6-1.png"), new ImageIcon("Movement7-1.png"), new ImageIcon("Movement8-1.png"), new ImageIcon("Movement9-1.png"), new ImageIcon("Movement10-1.png")
    };
    public static final ImageIcon[] PiercingLightAnimate = 
    {
        new ImageIcon("LucianQ1.png"), new ImageIcon("LucianQ1.png"), new ImageIcon("LucianQ2.png"), new ImageIcon("LucianQ2.png"), new ImageIcon("LucianQ3.png"), new ImageIcon("LucianQ3.png"), new ImageIcon("LucianQ4.png"), new ImageIcon("LucianQ4.png"), new ImageIcon("LucianQ5.png"), new ImageIcon("LucianQ5.png"), new ImageIcon("LucianQ6.png"), new ImageIcon("LucianQ6.png"), new ImageIcon("LucianQ7.png"), new ImageIcon("LucianQ7.png"), new ImageIcon("LucianQ8.png"), new ImageIcon("LucianQ8.png"), new ImageIcon("LucianQ9.png"), new ImageIcon("LucianQ9.png"), new ImageIcon("LucianQ10.png"), new ImageIcon("LucianQ10.png"), new ImageIcon("LucianQ11.png"), new ImageIcon("LucianQ11.png")
    };
    public static final ImageIcon[] PiercingLightAnimate2 = 
    {
        new ImageIcon("LucianQ1-1.png"), new ImageIcon("LucianQ1-1.png"), new ImageIcon("LucianQ2-1.png"), new ImageIcon("LucianQ2-1.png"), new ImageIcon("LucianQ3-1.png"), new ImageIcon("LucianQ3-1.png"), new ImageIcon("LucianQ4-1.png"), new ImageIcon("LucianQ4-1.png"), new ImageIcon("LucianQ5-1.png"), new ImageIcon("LucianQ5-1.png"), new ImageIcon("LucianQ6-1.png"), new ImageIcon("LucianQ6-1.png"), new ImageIcon("LucianQ7-1.png"), new ImageIcon("LucianQ7-1.png"), new ImageIcon("LucianQ8-1.png"), new ImageIcon("LucianQ8-1.png"), new ImageIcon("LucianQ9-1.png"), new ImageIcon("LucianQ9-1.png"), new ImageIcon("LucianQ10-1.png"), new ImageIcon("LucianQ10-1.png"), new ImageIcon("LucianQ11-1.png"), new ImageIcon("LucianQ11-1.png")
    };
    public static final ImageIcon[] TheCullingAnimate = 
    {
        new ImageIcon("LucianR1.png"), new ImageIcon("LucianR1.png"), new ImageIcon("LucianR2.png"), new ImageIcon("LucianR2.png")
    };
    public static final ImageIcon[] TheCullingAnimate2 = 
    {
        new ImageIcon("LucianR1-1.png"), new ImageIcon("LucianR1-1.png"), new ImageIcon("LucianR2-1.png"), new ImageIcon("LucianR2-1.png")
    };
    public static final ImageIcon[] bulletanimate = 
    {
        new ImageIcon("BasicAttack1.png"),new ImageIcon("BasicAttack1.png"), new ImageIcon("BasicAttack2.png"), new ImageIcon("BasicAttack2.png"),new ImageIcon("BasicAttack3.png"),new ImageIcon("BasicAttack3.png"), new ImageIcon("BasicAttack4.png"), new ImageIcon("BasicAttack4.png"),new ImageIcon("BasicAttack5.png"),new ImageIcon("BasicAttack5.png")
    };
    public static final ImageIcon[] bulletanimate2 = 
    {
        new ImageIcon("BasicAttack1-1.png"),new ImageIcon("BasicAttack1-1.png"), new ImageIcon("BasicAttack2-1.png"), new ImageIcon("BasicAttack2-1.png"),new ImageIcon("BasicAttack3-1.png"),new ImageIcon("BasicAttack3-1.png"), new ImageIcon("BasicAttack4-1.png"), new ImageIcon("BasicAttack4-1.png"),new ImageIcon("BasicAttack5-1.png"),new ImageIcon("BasicAttack5-1.png")
    };
    
    //-------------------------Thresh(Boss)-----------------------------
    
    public static final int ThreshMaxHealth = 10000;
    
    public static final ImageIcon[] ThreshAnimate = 
    {
        new ImageIcon("ThreshMovement1.png"), new ImageIcon("ThreshMovement1-1.png")
    };
}

