/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package senna.srevenge;

import java.awt.Graphics;
import javax.swing.ImageIcon;
import static senna.srevenge.Physics.PiercingLightAnimate;
import static senna.srevenge.Physics.PiercingLightAnimate2;

/**
 *
 * @author mingjo20
 */
public class TheCulling implements Physics{
    int w;
    int h;
    int velocity;
    int acceleration;
    int posx;
    int posy;
    int ind;
    ImageIcon pics;
    int dir;
    
    public TheCulling(int x, int y, int direction, int z)
    {
        w = 100;
        h = 21;
        posx = x + 50;
        posy = y + 6;
        ind = 0;
        pics = TheCullingAnimate[ind];
        dir = direction;
        if(dir == 1)//Lucian is facing left
        {
            velocity = -10;
            acceleration = -5;
        }
        else if(dir == 2)
        {
            velocity = 10;
            acceleration = 5;
        }
        if(z%2 == 1)
        {
            posy = posy + 4;
        }
        else if(z%2 == 0)
        {
            posy = posy - 4;
        }
    }
    
    public void update()
    {
        ind++;
        posx += velocity;
        velocity += acceleration;
        if(ind > 3)
        {
            ind = 0;
        }
        if(dir == 1)
        {
            pics = TheCullingAnimate2[ind];
        }
        else if(dir == 2)
        {
            pics = TheCullingAnimate[ind];
        }
    }
    
    public void draw(Graphics g)
    {
        if(dir == 2)
        {
            g.drawImage(pics.getImage(), posx, posy,w,h,null);
        }
        else if(dir == 1)
        {
            g.drawImage(pics.getImage(), posx-w-50, posy,w,h,null);
        }
    } 
}
