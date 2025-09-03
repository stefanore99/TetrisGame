import java.awt.BorderLayout;

import java.awt.Dimension;

import java.awt.Point;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;








public class TetrisGame extends KeyAnimationBoardFrame {



    @Override
    protected void processKey(KeyEvent e) {
        // TODO Auto-generated method stub

        if(e.getKeyCode()==KeyEvent.VK_LEFT)  //when the left arrow is pressed
        {
            ResetMatrice();


            if(y>1) {//checking that we don't exceed the board

                if(checkCollision(x, y-1, rotazione)==false)
                {

                    //if we can
                    y--;//we move the tetrimino left
                }

            }
        }

        else if(e.getKeyCode()==KeyEvent.VK_RIGHT) {
            ResetMatrice();
            //when the right arrow is pressed
            if(y+forma_attuale.getShapeWidth()+1<getBoardPanel().getColumns()) //checking that we don't exceed the board

            {
                if(checkCollision(x, y+1, rotazione)==false)
                {

                    //if we can
                    y++;//we move the tetrimino right
                }
            }
        }

        else if(e.getKeyCode()==KeyEvent.VK_DOWN) {

            ResetMatrice();
            //when the down arrow is pressed

            if(x+3+forma_attuale.getShapeHeight()<getBoardPanel().getRows()-1) {
                if(checkCollision(x+3, y, rotazione)==false)
                {


                    //if we can
                    incremento=3;//we move the tetrimino down faster

                }
            }
        }

        else if(e.getKeyCode()==KeyEvent.VK_UP) {
            ResetMatrice();

            if(checkCollision(x,y, rotazione+1)==false) {
                forma_attuale.rotate();

                rotazione++;
            }
        }
        else if(e.getKeyCode()==KeyEvent.VK_S) {
            if(getAnimationDelay()==150) {
                setAnimationDelay(300);
            }
            else setAnimationDelay(150);

        }
    }




    public boolean checkCollision(int X, int  Y, int rot)
    {

        Shape forma = new Shape(qualeforma, new Point(X,Y), matrice, rot);
        for(int i=0;i<forma.blocchi.size();i++) {

            if(matrice[forma.blocchi.get(i).x][forma.blocchi.get(i).y]==true)
            {

                return true;
            }
        }
        return false;
    }

    //a mathod to reset the matrix and repaint
    public void Reset() {


        for(int i=0;i<getBoardPanel().getRows();i++) {
            for(int j=0;j<getBoardPanel().getColumns();j++) {
                matrice[i][j]=false;
            }
        }

        getBoardPanel().clear();
        game.scacchiera();
        getBoardPanel().repaint();
        game.Cornice();

        //ad ogni animation step, ridisegno tutte le forme precedenti
        for(int i=0;i<forme.size();i++) {
            forme.get(i).DrawTo(game.getBoardPanel());

            //matrix elements are setted on true
        }
    }

    //a method to reset the matrix without painting anything, to use in key interaction
    public void ResetMatrice() {

        for(int i=0;i<getBoardPanel().getRows();i++) {
            for(int j=0;j<getBoardPanel().getColumns();j++) {
                matrice[i][j]=false;
            }
        }
        for(int i=0;i<forme.size();i++) {
            forme.get(i).UpdateMatrice();

        }

    }


    public boolean ControlloRigaPiena(int row) {
        for(int j=1;j<getBoardPanel().getColumns()-1;j++) { //starting from j=1 beacuse of the frame, same for cols-1

            if(matrice[row][j]==false) {

                return false;
            }
        }
        return true;
    }


    private static final long serialVersionUID = 1L;


    //constructor
    public  TetrisGame(String title, int rows, int cols, int size) {
        super(title, rows, cols, size);
        //creo una matrice di valori booleani
        matrice = new boolean [rows][cols]; //a matrix with boolean elements
        setAnimationDelay(300);
        for(int i=0;i<getBoardPanel().getRows();i++) {
            for(int j=0;j<getBoardPanel().getColumns();j++) {
                matrice[i][j]=false; //resets the matrix
            }
        }

    }
    //inizializing a list to save every tetrimino final position
    private List<Shape> forme = new ArrayList<Shape>();
    public static  List<Player> players_list = new ArrayList<Player>();



    public GameFrame game;

    public int x=0; //inizializing x and y to spawn tetriminos in right position
    public int y=7;
    public int qualeforma; //
    boolean[][] matrice = new boolean[rows][cols]; //matrix for collisions
    public static  int score; //to be updated every time a row is completed
    private Shape forma_attuale;
    public int incremento=1;
    public int rotazione=0;
    public static boolean gameover=false;
    public static String player_name;
    protected JButton menu;
    protected JButton aggiorna;



    @Override
    protected void animateInit() {

        qualeforma = (int)Math.floor(Math.random()*(7)+1);//creating a random number between 1 and 7
        forma_attuale = new Shape(qualeforma, new Point(x,y), matrice, rotazione);
        setAnimationDelay(delay);
        if(checkCollision(x, y, rotazione)==true) {
            //GameOver.GameOver();
            GameOver();
        }
    }
    /**
     *
     * Executes the next step in the animation.
     */
    @Override
    protected void animateNext() {


        Reset();


        if(x+incremento<getBoardPanel().getRows()-forma_attuale.getShapeHeight()) { //means that the tetrimino didn't reach the bottom

            if(checkCollision(x+incremento,y, rotazione)==false) {

                forma_attuale.DrawTo(getBoardPanel());

                x+=incremento;
                if(incremento!=1) {
                    incremento=1;
                }
                forma_attuale.setPosition(new Point(x,y));
            }
            else {
                stopAnimation();
                forma_attuale.DrawTo(game.getBoardPanel());
            }
        }
        //executing the animation until the tetrimino reaches the bottom of the board
        else {
            forma_attuale.DrawTo(game.getBoardPanel());	// when the tetrimino reaches the bottom of the board
            //we draw it for the last time
            stopAnimation();
        }
    }

    /**
     * Finalizes the animation (is called after the end of the animation).
     */
    @Override
    protected void animateFinal() {
        //salvo il tipo e la sua posizione finale in un array che poi inserisco nella lista
        //per conservare il tipo di shape e la sua posizione
        //final coordinates of tetrimino are saved in the "matrice", when true, there is a tetrimino


        forme.add(forma_attuale);
        x=0;
        y=7;
        rotazione=0;
        int righe_eliminate = 0;
        int indice=0;



        for(int i=getBoardPanel().getRows()-1;i>=0;i--) { //starting from the bottom
            if(ControlloRigaPiena(i)==true) {
                righe_eliminate++;
                indice=i;
                for(int j=0;j<forme.size();j++) {
                    for(int k=0;k<forme.get(j).blocchi.size();k++) {
                        if(forme.get(j).blocchi.get(k).x==i) { //we check every tetrimino block's x value
                            forme.get(j).IndDaElim.add(forme.get(j).blocchi.get(k)); //removing the block

                        }
                        forme.get(j).BlackRow(getBoardPanel());
                        repaint();
                    }

                }
                score++;


            }

        }
        if(righe_eliminate>0) {
            try {

                Thread.sleep(1000);//to actually see the black row
            } catch (InterruptedException e) {
                //
            }

            for(int i=0;i<forme.size();i++) {
                forme.get(i).RemoveBlocks();	//remove the completed row
            }


            //eliminiamo i tetriminos che non hanno piu neanche un blocco dalla lista
            for(int k=0;k<forme.size();k++) {
                if(forme.get(k).blocchi.isEmpty()==true) {
                    forme.remove(k);
                }
            }
        }
        //facciamo scendere i blocchi sopra alla riga eliminata
        if(righe_eliminate>0) {
            for(int k=0;k<forme.size();k++) {
                for(int h=0;h<forme.get(k).blocchi.size();h++) {

                    if(forme.get(k).blocchi.get(h).x<indice) {
                        forme.get(k).blocchi.get(h).x +=righe_eliminate;
                    }
                }
            }
        }

        if(gameover==false) {
            playAnimation();
        }


    }
    public String Crea_Stringa (String player, int punteggio) {




        String score = ("Player: " + player + "Score:  " + punteggio);

        return score;

    }



    JFrame frame = new JFrame();


    //a method to show the final score and close the game window
    public void GameOver() {
        //appena il gioco finisce, andiamo subito a leggere il file classifica
        Player.Salvataggio_Lista(players_list, "scoreboard.txt");
        gameover=true;
        stopAnimation();


        frame.setSize(400,300);
        frame.add( new InputPanel() );
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setTitle("GAME OVER");
        //showMessageDialog("Your score: " + score, "GAME OVER!");

        close();



    }



    class InputPanel extends JPanel
    {
        private JLabel playername;
        private  JTextField campo_di_testo;


        public InputPanel()
        {
            JLabel label3 = new JLabel("Your score is : " + score + "\t");
            label3.setBounds(-215, 150, 800, 50);
            label3.setHorizontalAlignment(JLabel.CENTER);


            add(label3);

            playername= new JLabel("Player Name: ");
            campo_di_testo = new JTextField(16);
            campo_di_testo.setBounds(100, 10, 16, 1);

            JButton close = new JButton("Conferma");



            close.addActionListener( new ActionListener()
                                     {
                                         public void actionPerformed(ActionEvent event)
                                         {
                                             player_name = campo_di_testo.getText();

                                             // NON FUNZIONA IL CHECK DEL NOME GIA ESISTENTE, CONTROLLA SOLO IL PRIMO DKY :(
                                             for(int i=0; i<players_list.size();i++) {
                                                 if(player_name.equals(players_list.get(i).name)) {

                                                     setLayout(null);


                                                     //creo il pulsante aggiorna specificandone le dimensioni e la posizone
                                                     aggiorna = new JButton ( "Aggiorna");
                                                     aggiorna.setBounds(50, 190, 95, 50);

                                                     //faccio lo stesso per il pulsante menu

                                                     menu = new JButton ( "Menù");
                                                     menu.setBounds(230, 190, 95, 50);


                                                     menu.setPreferredSize(new Dimension(400,400));
                                                     add(aggiorna, BorderLayout.CENTER);
                                                     menu.setPreferredSize(new Dimension(400,400));
                                                     add(menu, BorderLayout.CENTER);


                                                     JLabel label = new JLabel("Giocatore già esistente! Riprova o aggiorna esistente: ");
                                                     label.setBounds(-215, 75, 800, 50); // Imposta la posizione e le dimensioni della JLabel
                                                     label.setHorizontalAlignment(JLabel.CENTER); // Imposta l'allineamento orizzontale al centro
                                                     // label.setFont(new Font("Arial", Font.BOLD, 20)); // Imposta il font e lo stile del testo
                                                     // label.setForeground(Color.BLACK); // Imposta il colore del testo
                                                     add(label);



                                                     setSize(800, 550);
                                                     setLocationRelativeTo(null);
                                                     setResizable(false);
                                                     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                                                     setVisible(true);


                                                     //decidiamo cosa far fare a questi pulsanti

                                                     menu.addActionListener(new ActionListener() {

                                                         public void actionPerformed(ActionEvent e) {

                                                             //chiudo tutte le finestre e ritorno al punto iniziale
                                                             Window window = SwingUtilities.windowForComponent(menu);
                                                             for (Window finestre : Window.getWindows()) {
                                                                 finestre.dispose();
                                                             }
                                                             //riapro il gioco di nuovo
                                                             new Frame();
                                                         }
                                                     });

                                                     aggiorna.addActionListener(new ActionListener() {

                                                         public void actionPerformed(ActionEvent e) {

                                                             //scorro la lista di giocatori, quando trovo quello da cambiare
                                                             //sostituisco il vecchio valore score con quello nuovo
                                                             for(int i=0; i<players_list.size();i++) {
                                                                 if(players_list.get(i).name.equals(player_name) ) {


                                                                     players_list.get(i).score = score;
                                                                     players_list.remove(i);
                                                                     ScoreBoard.svuota_file("scoreboard.txt");
                                                                     Player.ordina_array(players_list);
                                                                     ScoreBoard.Stampa_Array_File(players_list, "scoreboard.txt");


                                                                 }
                                                             }



                                                             ScoreBoard.File_Classifica(player_name, score);

                                                         }
                                                     });

//
                                                     break;
                                                 }


                                                 //se invece non esiste nessun giocatore con quel nome
                                                 else if(player_name.equals(players_list.get(i).name)==false) {

                                                     JLabel label4 = new JLabel("Giocatore correttamente registrato!");
                                                     label4.setBounds(-215, 75, 800, 50); // Imposta la posizione e le dimensioni della JLabel
                                                     label4.setHorizontalAlignment(JLabel.CENTER); // Imposta l'allineamento orizzontale al centro
                                                     // label.setFont(new Font("Arial", Font.BOLD, 20)); // Imposta il font e lo stile del testo
                                                     // label.setForeground(Color.BLACK); // Imposta il colore del testo
                                                     add(label4);
                                                     setSize(800, 550);
                                                     setLocationRelativeTo(null);
                                                     setResizable(false);
                                                     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                                                     setVisible(true);

                                                     ScoreBoard.File_Classifica(player_name, score);
                                                     Player.Salvataggio_Lista(players_list, "scoreboard.txt");
                                                     Player.ordina_array(players_list);
                                                     ScoreBoard.Stampa_Array_File(players_list, "scoreboard.txt");

                                                     break;

                                                 }

                                             }

                                         }
                                     }
            );


            add( playername);
            add( campo_di_testo );

            add( close);

        }

    }

    public static void main(String[] args) {

        new Frame();

    }

}
