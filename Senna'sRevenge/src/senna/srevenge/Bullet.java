/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package senna.srevenge;

/**
 *
 * @author mingjo20
 */
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import static senna.srevenge.Physics.HIGH;
import static senna.srevenge.Physics.WIDE;

public class Bullet implements Physics{
    int w;
    int h;
    int velocity;
    int posx;
    int posy;
    int ind;
    ImageIcon pics;
    int dir;
    public Bullet(int x, int y, int direction)
    {
        w = 70;
        h = 20;
        posx = x - w + 50;
        posy = y - h + 25;
        ind = 0;
        pics = bulletanimate[ind];
        dir = direction;
        if(dir == 1)//Lucian is facing left
        {
            velocity = -50;
        }
        else if(dir == 2)
        {
            velocity = 50;
        }
    }
    public void update()
    {
        posx = posx + velocity;
        ind++;
        if(ind > 9)
        {
            ind = 9;
        }
        if(dir == 1)
        {
             pics = bulletanimate2[ind];
        }
        else if(dir == 2)
        {
             pics = bulletanimate[ind];
        }
    }
    
    public void draw(Graphics g)
    {
        g.drawImage(pics.getImage(), posx, posy,w,h,null);
    } 
}
