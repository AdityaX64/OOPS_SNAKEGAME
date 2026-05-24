
package snakegame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;





public class Board extends JPanel implements ActionListener {
    private Image apple;
    private Image dot;
    private Image head;
    
    private final int ALL_DOTS = 900;
    private final int DOT_SIZE = 10;
    private final int RANDOM_POS = 29;
    
    private int apple_x;
    private int apple_y;
    
    private final int x[]= new int[ALL_DOTS];
    private final int y[]= new int[ALL_DOTS];
    
    private boolean leftdirection = false;
    private boolean rightdirection = true;
    private boolean updirection = false;
    private boolean downdirection = false;
    
    private boolean in_game = true; 
            
    private int dots;
    private Timer timer;
    
    Board(){
        addKeyListener(new TAdapter());
        
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(300,300));
        setFocusable(true);
        loadImages();
        initGames();
        
    }
    
    public void loadImages(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/apple.png"));
        apple = i1.getImage();
        
         ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/dot.png"));
         dot = i2.getImage();
        
         ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("snakegame/icons/head.png"));
         head = i3.getImage();
    }
    
    public void initGames(){
        dots =3;
        
        for(int i=0; i<dots; i++){
            y[i]=50;
            x[i]=50- i*DOT_SIZE; //so that each time dot gets placed differenrt location not overlap
            
        }
        locateapple();
        timer = new Timer(140,this);
        timer.start();
        
        
    }
    
    public void locateapple(){
        int r = (int)(Math.random()*RANDOM_POS);
        apple_x = r* DOT_SIZE;
        
        r = (int)(Math.random()*RANDOM_POS);
        apple_y = r* DOT_SIZE;
        
        
    }
    
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
        draw(g);
    }
    public void draw(Graphics g){
        if(in_game){
        g.drawImage(apple,apple_x,apple_y,this); 
        
        for(int i = 0; i<dots; i++){
            if(i==0){
                g.drawImage(head,x[i],y[i],this);//getImage places the image at given coordinates
            }
            else{
                g.drawImage(dot,x[i],y[i],this);
            }
        }
           Toolkit.getDefaultToolkit().sync();
        }else{
            gameover(g);
        }
    }
    
    public void gameover(Graphics g){
        String msg = "Game Over!!!";
        Font font = new Font("SAN SERIF",Font.BOLD,14);
        FontMetrics metrices = getFontMetrics(font);
        g.setColor(Color.WHITE);
        g.setFont(font);
        g.drawString(msg ,(300 - metrices.stringWidth(msg))/2 , 300/2);
    }

        
        
     
    
    public void move(){
        for(int i = dots; i>0; i--){
            x[i] = x[i-1];//dots behind head come at position 1 in front taking head position so we need to move head only
            y[i] = y[i-1];
        }
        if(leftdirection){
            x[0] = x[0] - DOT_SIZE;
        }
         if(rightdirection){
            x[0] = x[0] + DOT_SIZE;
        }
          if(updirection){
            y[0] = y[0] - DOT_SIZE;
        }
           if(downdirection){
            y[0] = y[0] + DOT_SIZE;
        }
        
    }
    public void checkapple(){
        if((x[0]==apple_x)&&(y[0]==apple_y)){
            dots++;
            locateapple();
        }
    }
    
    public void checkcollision(){
        for(int i = dots; i>0; i--){
            if((i>4) && (x[0]==x[i]) && (y[0]==y[i])){
                in_game = false;
            }
        }
        
        if(y[0]>= 300){
            in_game = false;
        }
         if(x[0]>= 300){
            in_game = false;
        }
          if(y[0]<0){
            in_game = false;
        }
           if(x[0] < 0){
            in_game = false;
        }
           if(!in_game){
               timer.stop();
           }
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(in_game){
        checkcollision();
        checkapple();
        move(); //to move this class is implemented so that snake shows movement
        }
        repaint();//similar to pack refreshes the screen instantly 
    }
    
    public class TAdapter extends KeyAdapter{
        @Override
        public void keyPressed(KeyEvent e){
            int key = e.getKeyCode();
            
            if(key==KeyEvent.VK_LEFT && (!rightdirection)){
                leftdirection = true;
                updirection = false;
                downdirection = false;//cant do right direction false bcoz snake cant go left to right instantly
            }
            
              if(key==KeyEvent.VK_RIGHT && (!leftdirection)){
                rightdirection = true;
                updirection = false;
                downdirection = false;//cant do right direction false bcoz snake cant go left to right instantly
            }
              
                if(key==KeyEvent.VK_UP && (!downdirection)){
                updirection = true;
                leftdirection = false;
                rightdirection = false;//cant do right direction false bcoz snake cant go left to right instantly
            }
                
                  if(key==KeyEvent.VK_DOWN && (!updirection)){
                downdirection = true;
                leftdirection = false;
                rightdirection = false;//cant do right direction false bcoz snake cant go left to right instantly
            }
            
        }
        
    }
    
}
