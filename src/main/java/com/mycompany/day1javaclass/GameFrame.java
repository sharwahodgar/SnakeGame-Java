
package com.mycompany.day1javaclass;

import javax.swing.JFrame;

public class GameFrame extends JFrame {
    public GameFrame(){
      GamePanel g = new GamePanel();
      this.add(new GamePanel());
      this.setTitle("Snake Game");
      this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      this.setResizable(false);
      this.pack();
      this.setVisible(true);
      this.setLocationRelativeTo(null);
      
}
}
