/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package senna.srevenge;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.ImageIcon;

/**
 *
 * @author mingjo20
 */
public class Lucian implements Physics{
    public int Health = MAXhealth;         //Total health of a player
    public int Mana = MAXmana;           //Total mana of a player
    public int AttackDamage = 50;    //Basic attack does 20 damage per hit
    public int Defence = 30;         //0~100 precentage -- 50 means it blocks 50 percent of attackdamage.
    public int posx;
    public int posy;
    public int size;
    public ImageIcon pics;
    public int count;
    public int ind;
    public int dir;
    public int prevdir;
    
    public Lucian()
    {
        size = 50;
        posx = 200;
        posy = HIGH-170 - size;
        ind = 0;
        count = 0;
        pics = animate[ind];
        dir = 2;
        prevdir = dir;
    }
    
    public void update(int direction)
    {
        ind++;
        if(direction == 0)          //JUMP
        {
            if(prevdir == 2)
            {
                ind = 2;
            }
            else if(prevdir == 1)
            {
                ind = 12;
            }
        }
        else if(direction == 1)     //LEFT
        {
            dir = direction;
            prevdir = dir;
            posx = posx - 20;
            if(ind < 10 || ind > 16)
            {
                ind = 10;
            }
        }
        else if(direction == 2)     //RIGHT
        {
            dir = direction;
            prevdir = dir;
            posx = posx + 20;
            if(ind > 6)
            {
                ind = 0;
            }
        }   
        else if(direction == 3)     //BasicAttack
        {
            if(prevdir == 1)
            {
                if(ind < 17 || ind > 18)
                {
                    ind = 17;
                }
            }
            else if(prevdir == 2)
            {
                if(ind < 7 || ind > 8)
                {
                    ind = 7;
                }
            } 
        }
        else if(direction == 4)     //Using Q
        {
            if(prevdir == 1)
            {
                ind = 9;
            }
            else if(prevdir == 2)
            {
                ind = 19;
            } 
        }
        else if(direction == 5)     //Using R
        {
            if(prevdir == 1)
            {
                if(ind < 17 || ind > 18)
                {
                    ind = 17;
                }
            }
            else if(prevdir == 2)
            {
                if(ind < 7 || ind > 8)
                {
                    ind = 7;
                }
            }
        }
        pics = animate[ind];
    }
    
    public void updateJump(int v)
    {
        posy += v;
    }
    
    public void updateHealth(int h)
    {
        
    }
    
    public void updateMana(int m)
    {
        if(m == 0)
        {
            Mana = Mana - 10;
        }
        else
        {
            Mana = Mana - 30;
        }
    }
    
    public void ManaRegen()
    {
        if(Mana < MAXmana)
        {
            Mana++;
        }
    }
    
    public void HealthRegen()
    {
        if(Health < MAXhealth)
        {
            Health++;
        }
    }
    
    public void draw(Graphics g)
    {
        g.setColor(Color.WHITE);
        g.setColor(Color.GREEN);
        g.fillRect(0, HIGH-170, WIDE, 170);
        
        g.setColor(Color.BLACK);
        g.fillRect(160, HIGH-162, 320, 150);
        g.setColor(Color.YELLOW);
        g.drawString("Attack Damage: " + AttackDamage, 300, HIGH-100);
        g.drawString("Defense:           " + Defence, 300, HIGH-50);
        g.setColor(Color.GRAY);
        g.fillOval(97, HIGH-167, 367/2+6, 310/2+6);
        ImageIcon profile = new ImageIcon("LucProfilePic.png");
        g.drawImage(profile.getImage(), 100, HIGH-170, 367/2, 310/2, null);
        
        g.setColor(Color.RED);
        g.fillRect(WIDE/2-Health/2, 850, Health, 50);
        g.setColor(Color.BLUE);
        g.fillRect(WIDE/2-Mana/2, 900, Mana, 50);
        g.setColor(Color.YELLOW);
        g.drawString("Health: " + Health, WIDE/2-25, 880);
        g.setColor(Color.YELLOW);
        g.drawString("Mana: " + Mana, WIDE/2-25, 930);
        g.drawImage(pics.getImage(), posx, posy, size,size,null);
    } 
}

