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
import java.awt.Dimension; 
import java.awt.Graphics; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import java.util.ArrayList;
import java.util.TimerTask;
import javax.swing.ImageIcon;
import javax.swing.JFrame; 
import javax.swing.JPanel; 
import javax.swing.Timer; 
 
 
public class Visual implements ActionListener, KeyListener, Physics {
 
    private JFrame frame;       //REQUIRED! The outside shell of the window
    public DrawingPanel panel;  //REQUIRED! The interior window
    private Timer visualtime;   //REQUIRED! Runs/Refreshes the screen. 
   
    //any other variables needed, go here.
    public State gamestate;
    public Lucian Luc;
    public Thresh Thre;
    public ArrayList<Bullet> b;
    public ArrayList<PiercingLight> Q;
    public ArrayList<TheCulling> R;
    public boolean jump;
    public int gravity;
    public int velocity;
    public int cullingctr;
    public boolean qtimer;
    public boolean rtimer;
    public boolean atimer;
    public boolean ratimer;
    public boolean bb;
    public boolean qb;
    public int actr;
    public int qctr;
    public int rctr;
    public int jctr;
    public int regenctr;
    public int ractr;
    public int mctr;
    public int qtime;
    public int rtime;
    public int atime;
    public int regentime;
    public int ratime;
    public int mtime;
    public int rapasttime;
    public int mpasttime;
    public boolean choseplay;
 
    public Visual()
    {
        //This block of code is fairly constant for all visual applications
        //Just change the "Visual Java Goodness" text and change the Dimensions (if you want)
        frame = new JFrame("Senna's Revenge");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel = new DrawingPanel();
        panel.setPreferredSize(new Dimension(WIDE, HIGH)); //width, height in #pixels.
        frame.getContentPane().add(panel);
        panel.setFocusable(true);
        panel.requestFocus();
        panel.addKeyListener(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true); 
 
        
        //Initialize all global variables here:  
        Initialize();
 
        
        //This block of code is fairly constant too -- always have it.
        visualtime = new Timer(20, this);     
        visualtime.start();   //actionperformed() begins and repeats every 20 clicks
    } 
 
    public void Initialize()
    {
        //Initialize all global variables here:  
        gamestate = State.INTRO;
        Luc = new Lucian();
        Thre = new Thresh();
        b = new ArrayList<>();
        Q = new ArrayList<>();
        R = new ArrayList<>();
        choseplay = false;
        jump = false;
        gravity = 1;
        velocity = -25;
        cullingctr = 0;
        qtimer = false;
        rtimer = false;
        atimer = false;
        ratimer = false;
        bb = true;
        qb = true;
        qctr = -1;
        rctr = -1;
        actr = -1;
        jctr = 0;
        regenctr = -1;
        ractr = -1;
        mctr = -1;
        qtime = 0;
        rtime = 0;
        atime = 0;
        regentime = 0;
        ratime = 0;
        mtime = 0;
        rapasttime = ratime;
        mpasttime = mtime;
    }
  
    public void actionPerformed(ActionEvent e)
    {    
        if(gamestate == State.INTRO) updateIntro(e);
        else if(gamestate == State.PLAY) updatePlay(e);
        else if(gamestate == State.EXIT) updateExit(e);
        panel.repaint();  //REQUIRED: refreshes the output screen
    }
    
    public void updateIntro(ActionEvent e)
    {
    }
    public void updatePlay(ActionEvent e)
    {
        for(int x = 0; x < b.size(); x++)
        {
            b.get(x).update();
            if(b.get(x).posx == 0 || b.get(x).posx == WIDE)
            {
                b.remove(x);
            }
        }
        for(int x = 0; x < Q.size(); x++)
        {
            Luc.update(4);
            Q.get(x).update();
            if(Q.get(x).ind > 20)
            {
                Q.remove(x);
            }
        }
        for(int x = 0; x < R.size(); x++)
        {
            R.get(x).update();
            if(R.get(x).posx == 0 || R.get(x).posx == WIDE)
            {
                R.remove(x);
            }
        }
        QTimer();
        RTimer();
        AttackSpeed();
        Jump();
        Regen();
        RActiveTimer();
        Movement();
        Damaged();
    }
    public void updateExit(ActionEvent e)
    {
        
    }
    
    public void Regen()
    {
        regenctr++;
        if(regenctr%62 == 0)
        {
            Luc.HealthRegen();
            Luc.ManaRegen();
        }
    }
    
    public void QTimer()
    {
        if(qtimer == true)
        {
            qctr++;
            if(qctr%31 == 0)
            {
                qtime++;
            }
            if(qtime == 10)
            {
                qctr = 0;
                qtime = 0;
                qtimer = false;
            }
        }
    }
    
    public void AttackSpeed()
    {
        if(atimer == true)
        {
            actr++;
            if(actr%15 == 0)
            {
                atime++;
            }
            if(atime == 1)
            {
                actr = 0;
                atime = 0;
                atimer = false;
            }
        }
    }
    
    public void RTimer()
    {
        if(rtimer == true)
        {
            rctr++;
            if(rctr%31 == 0)
            {
                rtime++;
            }
            if(rtime == 30)
            {
                rctr = 0;
                rtime = 0;
                rtimer = false;
            }
        }
    }
    
    public void Jump()
    {
        if(jump == true)
        {
            jctr++;
            if(jctr >= 52)
            {
                jctr = 0;
                velocity = -25;
                jump = false;
            }
            else
            {
                Luc.updateJump(velocity);
                velocity += gravity;
            }  
        }
    }
    
    public void RActiveTimer()
    {
        if(ratimer == true)
        {
            rapasttime = ratime;
            ractr++;
            if(ractr%7 == 0)
            {
                ratime++;
            }
            if(ratime == 10)
            {
                ractr = 0;
                ratime = 0;
                cullingctr = 0;
                bb = true;
                qb = true;
                ratimer = false;
            }
            if(ratime == rapasttime + 1)
            {
                R.add(new TheCulling(Luc.posx, Luc.posy, Luc.dir, cullingctr));
                Luc.update(5);
                cullingctr++;
            }
        }
    }
    
    public void Movement()
    {
        mpasttime = mtime;
        mctr++;
        if(mctr%15 == 0)
        {
            mtime++;
        }
        if(mtime == mpasttime + 1)
        {
            int diff = Luc.posx - Thre.posx;
            Thre.update(diff);
        }
    }
    
    public void Damaged()
    {
        
    }
    
    public void keyPressed(KeyEvent e)  //This are commands that execute anytime 
    {                                   //  you press a key.  You can put more of these
                                        //  in your code, if you want them - just follow the pattern
        if(e.getKeyCode() == KeyEvent.VK_SPACE && gamestate != State.INTRO)
        {
            if(gamestate == State.INTRO) gamestate = State.PLAY;
            else if(gamestate == State.PLAY) gamestate = State.EXIT;
            else if(gamestate == State.EXIT) System.exit(0);    
        }
        if(gamestate == State.INTRO)
        {
            if(e.getKeyCode() == KeyEvent.VK_RIGHT) choseplay = true;
            if(e.getKeyCode() == KeyEvent.VK_LEFT) choseplay = false;
            if(e.getKeyCode() == KeyEvent.VK_SPACE) choseplay = !choseplay;
            if(e.getKeyCode() == KeyEvent.VK_ENTER && choseplay) gamestate = State.PLAY;
            if(e.getKeyCode() == KeyEvent.VK_ENTER && !choseplay) System.exit(0);
        }
        if(gamestate == State.PLAY)
        {
            if(e.getKeyCode() == KeyEvent.VK_UP && jump == false)
            {
                jump = true;
                Luc.update(0);
            }
            if(e.getKeyCode() == KeyEvent.VK_LEFT && Luc.posx > 0) Luc.update(1);
            if(e.getKeyCode() == KeyEvent.VK_RIGHT && Luc.posx < WIDE-145) Luc.update(2);
            if(e.getKeyCode() == KeyEvent.VK_F && atimer == false && bb == true)
            {
                b.add(new Bullet(Luc.posx, Luc.posy, Luc.dir));
                Luc.update(3);
                atimer = true;
                actr = 0;
            }
            if(e.getKeyCode() == KeyEvent.VK_Q && qtimer == false && Luc.Mana >= 10 && qb == true)
            {
                Q.add(new PiercingLight(Luc.posx, Luc.posy, Luc.dir));
                Luc.update(4);
                Luc.updateMana(0);
                qtimer = true;
                qctr = 0;
            }
            if(e.getKeyCode() == KeyEvent.VK_R && rtimer == false && Luc.Mana >= 30)
            {
                R.add(new TheCulling(Luc.posx, Luc.posy, Luc.dir, cullingctr));
                Luc.updateMana(1);
                bb = false;
                qb = false;
                rtimer = true;
                rctr = 0;
                ratimer = true;
                ractr = 0;
            }
            
        }
        if(e.getKeyCode() == KeyEvent.VK_ENTER)
        {

        }

        if(e.getKeyCode() == KeyEvent.VK_DELETE)
        {

	}    

        if(e.getKeyCode() == KeyEvent.VK_ESCAPE)
            System.exit(0); 
    }
    
    public void keyTyped(KeyEvent e) {  }   //not used
    public void keyReleased(KeyEvent e) {  }//not used
        
//BIG NOTE:  The coordinate system for the output screen is as follows:     
//  (x,y) = (0,0) is the TOP LEFT corner of the output screen;    
//  (x,y) = (800,0) is the TOP RIGHT corner of the output screen;     
//  (x,y) = (0,500) is the BOTTOM LEFT corner of the screen;   
//  (x,y) = (800,500) is the BOTTOM RIGHT corner of the screen;


//REMEMBER::
// Strings are referenced from their BOTTOM LEFT corner.
// Virtually all other objects (Rectangles, Ovals, Images...) are referenced from their TOP LEFT corner.


    private class DrawingPanel extends JPanel implements Physics { 
        public void paintComponent(Graphics g)         
        {
            super.paintComponent(g);
            panel.setBackground(Color.black);
            
            //governs all of the drawing on the screen
            //called everytime repaint is called.
            
       
            if(gamestate == State.INTRO) drawIntro(g);
            else if(gamestate == State.PLAY) drawPlay(g);
            else if(gamestate == State.EXIT) drawExit(g);
           
            
        }
        
        public void drawIntro(Graphics g)
        {
           panel.setBackground(Color.BLACK);
           g.setColor(Color.BLACK);
           ImageIcon pics = new ImageIcon("titlescreen.png");
           g.drawImage(pics.getImage(),WIDE/2-280, HIGH/2-122, 500, 244, null);
           ImageIcon pics2 = new ImageIcon("title.png");
           g.drawImage(pics2.getImage(),WIDE/2-150, HIGH/2+70, 250, 99, null);
           g.setColor(Color.YELLOW);
           g.drawString("Exit", WIDE/2-180, HIGH/2+200);
           g.drawString("Play", WIDE/2+100, HIGH/2+200);
           g.setColor(Color.YELLOW);
           if(!choseplay)
               g.fillRect(WIDE/2-200, HIGH/2+190, 10, 10);
           else
               g.fillRect(WIDE/2+80, HIGH/2+190, 10, 10);
        }
        public void drawPlay(Graphics g)
        {
           g.setFont(plain);
           g.setColor(Color.YELLOW);
           Color timecolor = new Color(206, 206, 206, 200);
           panel.setBackground(Color.BLACK);
           ImageIcon pics = new ImageIcon("Ability1.png");
           g.drawImage(pics.getImage(),100, 100, 100, 100, null);
           ImageIcon pics2 = new ImageIcon("Ability2.png");
           g.drawImage(pics2.getImage(),100, 300, 100, 100, null);
           if(qtimer == true)
           {
               g.setColor(timecolor);
               g.fillRect(100, 100+qtime*10, 100, 100-qtime*10);
               g.setColor(Color.WHITE);
               g.setFont(timerfont);
               if(qtime == 0)
               {
                   g.drawString(""+(10-qtime), 117, 165);
               }
               else
               {
                   g.drawString(""+(10-qtime), 138, 165);
               }
               g.setFont(plain);
               g.setColor(Color.YELLOW);
           }
           if(rtimer == true)
           {
               g.setColor(timecolor);
               g.fillRect(100, 300+(rtime*100/30), 100, 100-(rtime*100/30));
               g.setColor(Color.WHITE);
               g.setFont(timerfont);
               if(rtime <= 20)
               {
                   g.drawString(""+(30-rtime), 117, 365);
               }
               else
               {
                   g.drawString(""+(30-rtime), 138, 365);
               }
               g.setFont(plain);
               g.setColor(Color.YELLOW);
           }
           g.drawString("Q: Piercing Light", 80, 80);
           g.drawString("R: The Culling", 92, 280);
           Luc.draw(g);
           for(int x = 0; x < b.size(); x++)
           {
               b.get(x).draw(g);
           }
           for(int x = 0; x < Q.size(); x++)
           {
               Q.get(x).draw(g);
           }
           for(int x = 0; x < R.size(); x++)
           {
               R.get(x).draw(g);
           }
           
           //------------------------------------Thresh-------------------------------------
           Thre.draw(g);
           
        }
        public void drawExit(Graphics g)
        {
           panel.setBackground(Color.BLACK); 
        }
    }
}
