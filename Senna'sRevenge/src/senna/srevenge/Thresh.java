/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package senna.srevenge;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import static senna.srevenge.Physics.HIGH;
import static senna.srevenge.Physics.MAXhealth;
import static senna.srevenge.Physics.MAXmana;
import static senna.srevenge.Physics.WIDE;
import static senna.srevenge.Physics.animate;

/**
 *
 * @author mingjo20
 */
public class Thresh implements Physics{
    public int Health = ThreshMaxHealth;        //Total health of a Thresh(Boss)
    public int AttackDamage = 50;               //If a player gets hit by a Thresh(boss), gets 50 damage.
    public int Defence = 30;                    //0~100 precentage -- 50 means it blocks 50 percent of attackdamage.
    public int posx;
    public int posy;
    public int size;
    public ImageIcon pics;
    public int ind;
    public int dir;
    public int prevdir;
    public int velocity;
    public int acc;
    
    public Thresh()
    {
        size = 100;
        posx = 1500;
        posy = HIGH-170 - size;
        ind = 0;
        pics = ThreshAnimate[ind];
        dir = 1;
        prevdir = dir;
        velocity = 10;
        acc = 5;
    }
    
    public void update(int dif)
    {
        velocity += acc;
        if (dif >= -50 && dif <= 50)
        {
            velocity = 10;
        }
        else if(dif < 0)     //LEFT
        {
            dir = 1;
            prevdir = dir;
            posx = posx - velocity;
            if(ind != 1)
            {
                ind = 1;
            }
        }
        else if(dif > 0)     //RIGHT
        {
            dir = 2;
            prevdir = dir;
            posx = posx + velocity;
            if(ind != 0)
            {
                ind = 0;
            }
        }
        
        pics = ThreshAnimate[ind];
    }
    
    
    public void updateHealth(int h)
    {
        
    }
    
    public void Attack(int type)
    {
        if(type == 0)               //Throw a chain
        {
            
        }
        else                        //Summons souls
        {
            
        }
    }
    
    public void draw(Graphics g)
    {
//        g.setColor(Color.WHITE);
//        g.setColor(Color.GREEN);
//        g.fillRect(0, HIGH-170, WIDE, 170);
//        
//        g.setColor(Color.BLACK);
//        g.fillRect(160, HIGH-162, 320, 150);
//        g.setColor(Color.YELLOW);
//        g.drawString("Attack Damage: " + AttackDamage, 300, HIGH-100);
//        g.drawString("Defense:           " + Defence, 300, HIGH-50);
//        g.setColor(Color.GRAY);
//        g.fillOval(97, HIGH-167, 367/2+6, 310/2+6);
//        ImageIcon profile = new ImageIcon("LucProfilePic.png");
//        g.drawImage(profile.getImage(), 100, HIGH-170, 367/2, 310/2, null);
//        
//        g.setColor(Color.RED);
//        g.fillRect(WIDE/2-Health/2, 850, Health, 50);
//        g.setColor(Color.BLUE);
//        g.setColor(Color.YELLOW);
//        g.drawString("Health: " + Health, WIDE/2-25, 880);
//        g.setColor(Color.YELLOW);
        g.drawImage(pics.getImage(), posx, posy, size,size,null);
    } 
}
