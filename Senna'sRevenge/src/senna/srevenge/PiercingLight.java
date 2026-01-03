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

public class PiercingLight implements Physics{
    int w;
    int h;
    int posx;
    int posy;
    int ind;
    ImageIcon pics;
    int dir;
    
    public PiercingLight(int x, int y, int direction)
    {
        w = 500;
        h = 50;
        posx = x + 50;
        posy = y - 11;
        ind = 0;
        pics = PiercingLightAnimate[ind];
        dir = direction;
    }
    
    public void update()
    {
        ind++;
        if(ind > 21)
        {
            ind = 0;
        }
        if(dir == 1)
        {
            pics = PiercingLightAnimate2[ind];
        }
        else if(dir == 2)
        {
            pics = PiercingLightAnimate[ind];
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
