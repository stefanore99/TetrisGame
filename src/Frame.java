import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.Color;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Insets;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;


import javax.swing.*;

public class Frame extends BoardFrame {





    private JButton newgame;
    private JButton scoreboard;
    private JButton controls;
    private JButton exit;
    private JButton sfondo;
    private JButton admin;
    private JButton easteregg;




    public Frame() {

        super ("Tetris", 1920,1080);

        setLayout(null);




        //PRIMO PULSANTE PER INIZIARE NUOVO GIOCO
        newgame = new JButton ( "New Game");
        newgame.setBounds(38, 50, 100, 50);
        Image image_newgame = readImage(new File("newgamebutton.jpg"));

        ImageIcon icon_newgame = new ImageIcon(image_newgame);
        //newgame.setPreferredSize(new Dimension(400,400));
        newgame.setIcon(icon_newgame);
        newgame.setBackground(Color.black);




        //SECONDO PULSANTE PER MOSTRARE LA CLASSIFICA

        scoreboard = new JButton ( "Scoreboard");

        Image image_score = readImage(new File("ScoreButton.jpg"));
        ImageIcon icon_score = new ImageIcon(image_score);
        //scoreboard.setPreferredSize(new Dimension(400,400));
        scoreboard.setIcon(icon_score);
        scoreboard.setBounds(38, 150, 100, 50);
        scoreboard.setBackground(Color.black);

        //TERZO PULSANTE PER VISUALIZZARE I COMANDO DEL GIOCO


        controls = new JButton ("Controls");
        Image image_controls = readImage(new File("ControlsButton.jpg"));
        ImageIcon icon_controls = new ImageIcon(image_controls);
        //controls.setPreferredSize(new Dimension(400,400));
        controls.setIcon(icon_controls);
        controls.setBounds(38, 250, 100, 50);
        controls.setBackground(Color.black);

        //QUARTO PULSANTE PER CHIUDERE IL GIOCO
        exit = new JButton ("Exit");
        Image image_exit = readImage(new File("QuitButton.jpg"));
        ImageIcon icon_exit = new ImageIcon(image_exit);
        //exit.setPreferredSize(new Dimension(400,400));
        exit.setIcon(icon_exit);
        exit.setBounds(38, 350, 100, 50);
        exit.setBackground(Color.black);

        sfondo = new JButton ("Sfondo");
        Image image_sfondo = readImage(new File("sfondo1.jpg"));
        ImageIcon icon_sfondo = new ImageIcon(image_sfondo);
        //sfondo.setPreferredSize(new Dimension(400,400));
        sfondo.setIcon(icon_sfondo);
        sfondo.setBounds(170, 0, 620, 500);

        admin = new JButton ("Admin Login");
        admin.setBackground(Color.black);
        Image image_admin = readImage(new File("login.jpg"));
        ImageIcon icon_admin = new ImageIcon(image_admin);
        admin.setPreferredSize(new Dimension(400,400));
        admin.setIcon(icon_admin);
        admin.setBounds(0, 440, 50, 50);

        easteregg = new JButton ("Admin Login");
        easteregg.setBackground(Color.black);
        Image image_easteregg = readImage(new File("greenmatte.jpg"));
        ImageIcon icon_easteregg = new ImageIcon(image_easteregg);
        easteregg.setPreferredSize(new Dimension(400,400));
        easteregg.setIcon(icon_easteregg);
        easteregg.setBounds(140, 470, 50, 35);
        //rendiamo i bordi invisibili altrimenti il pulsante si vedrebbe subito
        easteregg.setBorderPainted(true);
        easteregg.setContentAreaFilled(false);
        easteregg.setMargin(new Insets(0, 0, 0, 0));
        easteregg.setBorder(BorderFactory.createEmptyBorder());




        newgame.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                close();

                TetrisGame AnimFrame = new TetrisGame("Tetris Game", 20, 16, 30);
                AnimFrame.showMessageDialog("\n\n\u2191     to rotate clockwise\n\u2190    to move left\n\u2192   to move right\n\u2193    to move down faster\n S   1X speed <--> 2X speed\n\n LET'S GO!", "Tetris Game");
                BoardPanel board = AnimFrame.getBoardPanel();
                board.setBackground(Color.WHITE);
                AnimFrame.setResizable(false);

                AnimFrame.game = new GameFrame(board, AnimFrame.matrice);//building the game object in order to call methods from tetris game class
                //AnimFrame.game.scacchiera();//applies the chessboard pattern
                //AnimFrame.game.Cornice();//applies the dark gray frame

                AnimFrame.start();

                board.repaint();
                AnimFrame.playAnimation();

            }

            public void mouseEntered(MouseEvent e) {
                Image image_newgame = readImage(new File("newgamebutton_S.jpg"));
                ImageIcon icon_newgame = new ImageIcon(image_newgame);
                newgame.setIcon(icon_newgame);
                newgame.setForeground(Color.red);;
            }


            public void mouseExited(MouseEvent e) {
                newgame.setForeground(Color.BLACK);
                newgame.setIcon(icon_newgame);
            }
        });





        scoreboard.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                String filename = "scoreboard.txt";
                Rimuovi_righe_vuote.Rimuovi_righe_vuote(filename);



                showMessageDialog(ScoreBoard.leggi_primi10("scoreboard.txt"), "All-time Scoreboard");

            }


            public void mouseEntered(MouseEvent e) {
                Image image_score = readImage(new File("ScoreButton_S.jpg"));
                ImageIcon icon_score = new ImageIcon(image_score);
                scoreboard.setIcon(icon_score);
                scoreboard.setForeground(Color.red);;
            }


            public void mouseExited(MouseEvent e) {
                scoreboard.setForeground(Color.BLACK);
                scoreboard.setIcon(icon_score);
            }
        });




        controls.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                showMessageDialog("Game Controls:\n\n\u2191     to rotate clockwise\n\u2190    to move left\n\u2192   to move right\n\u2193    to move down faster\n S   1X speed <--> 2X speed\n\n ", "CONTROLS");
            }


            public void mouseEntered(MouseEvent e) {
                Image image_controls = readImage(new File("ControlsButton_S.jpg"));
                ImageIcon icon_controls = new ImageIcon(image_controls);
                controls.setIcon(icon_controls);
                controls.setForeground(Color.red);;
            }


            public void mouseExited(MouseEvent e) {
                controls.setForeground(Color.BLACK);
                controls.setIcon(icon_controls);
            }
        });

        exit.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }


            public void mouseEntered(MouseEvent e) {
                Image image_exit = readImage(new File("QuitButton_S.jpg"));
                ImageIcon icon_exit = new ImageIcon(image_exit);
                exit.setIcon(icon_exit);
                exit.setForeground(Color.red);;
            }


            public void mouseExited(MouseEvent e) {
                exit.setForeground(Color.BLACK);
                exit.setIcon(icon_exit);
            }
        });



        sfondo.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                showMessageDialog("Easter Egg started...\n In this Menu, a button has been hidden...", "");

            }
        });




        admin.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                new LoginFrame();


            }
        });

        easteregg.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                new Easter_Egg();

            }


            public void mouseEntered(MouseEvent e) {
                Image image_uovo = readImage(new File("uovo.jpg"));
                ImageIcon icon_uovo = new ImageIcon(image_uovo);
                easteregg.setIcon(icon_uovo);


            }


            public void mouseExited(MouseEvent e) {
                easteregg.setIcon(icon_easteregg);
                easteregg.setBounds(140, 470, 50, 35);
                easteregg.setBorderPainted(true);
                easteregg.setContentAreaFilled(false);
                easteregg.setMargin(new Insets(0, 0, 0, 0));
                easteregg.setBorder(BorderFactory.createEmptyBorder());
            }
        });

        //ora aggiugno componenti





        getContentPane().setBackground(Color.GREEN);

        add(newgame, BorderLayout.CENTER);
        add(scoreboard, BorderLayout.EAST);
        add(controls, BorderLayout.PAGE_END);
        add(exit, BorderLayout.PAGE_START);
        add(sfondo, BorderLayout.CENTER);
        add(admin);
        add(easteregg);



        setSize(800, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);




    }




    public static void main(String[] args) {

        new Frame();
    }
}
