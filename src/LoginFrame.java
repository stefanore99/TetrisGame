import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class LoginFrame extends JFrame {

    private JButton login_button;
    private JLabel password_label;
    private JTextField password_field;
    private String pass_speleers = "speleers";
    private String pass_zuliani = "zuliani";
    private String pass_re = "re";
    private JLabel errore;
    private JButton menu_button;
    private JButton riprova;
    private JLabel giusto;
    private JButton modifica;


    public LoginFrame() {
        super("Login");

        login_button = new JButton("Login");
        password_label = new JLabel("Password: ");
        password_field = new JTextField(30);

        login_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String password = password_field.getText();

                if (password.equals(pass_speleers) || password.equals(pass_zuliani) || password.equals(pass_re)) {
                    clearFrame();
                    giusto = new JLabel("Accesso Consentito! Vuoi modificare manualmente la classifica?");
                    giusto.setBounds(50, 25, 550, 120); // Imposta la posizione e le dimensioni della JLabel
                    giusto.setHorizontalAlignment(JLabel.CENTER); // Imposta l'allineamento orizzontale al centro

                    menu_button = new JButton("Menu");
                    menu_button.setBounds(330, 150, 150, 70);
                    menu_button.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {
                            //copiato dalla classe TetrisGame
                            //chiudo tutte le finestre e ritorno al punto iniziale
                            Window window = SwingUtilities.windowForComponent(menu_button);
                            for (Window finestre : Window.getWindows()) {
                                finestre.dispose();
                            }


                            //riapro il gioco di nuovo
                            new Frame();
                        }

                    });

                    modifica = new JButton("Modifica");
                    modifica.setBounds(100, 150, 150, 70);
                    modifica.addActionListener(new ActionListener() {
                        //con il pulsante modifica apriamo il file di testo contenente la classifica
                        public void actionPerformed(ActionEvent e) {
                            File file = new File("scoreboard.txt");
                            //dopo aver creato un nuovo oggetto di tipo file, tramite la classe desktop apriremo il file nel blocco note del pc
                            try {
                                Desktop.getDesktop().edit(file);
                            } catch (IOException e1) {
                                // TODO Auto-generated catch block
                                e1.printStackTrace();
                            }
                        }
                    });

                    add(giusto);
                    add(menu_button);
                    add(modifica);


                }
                else {
                    // Password non valida
                    clearFrame();
                    errore = new JLabel("Accesso Negato! Sicuro di essere un Admin??? Riprova o torna al Menù");
                    errore.setBounds(50, 25, 550, 120); // Imposta la posizione e le dimensioni della JLabel
                    errore.setHorizontalAlignment(JLabel.CENTER); // Imposta l'allineamento orizzontale al centro

                    menu_button = new JButton("Menu");
                    menu_button.setBounds(330, 150, 150, 70);
                    menu_button.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {
                            //copiato dalla classe TetrisGame
                            //chiudo tutte le finestre e ritorno al punto iniziale
                            Window window = SwingUtilities.windowForComponent(menu_button);
                            for (Window finestre : Window.getWindows()) {
                                finestre.dispose();
                            }



                            //riapro il gioco di nuovo
                            new Frame();
                        }

                    });

                    riprova = new JButton("Riprova");
                    riprova.setBounds(100, 150, 150, 70);
                    riprova.addActionListener(new ActionListener() {
                        //con il pulsante modifica apriamo il file di testo contenente la classifica
                        public void actionPerformed(ActionEvent e) {
                            Window window = SwingUtilities.windowForComponent(menu_button);
                            for (Window finestre : Window.getWindows()) {
                                finestre.dispose();
                            }
                            new LoginFrame();

                        }
                    });

                    add(errore);
                    add(menu_button);
                    add(riprova);



                }
            }
        });

        setLayout(null);

        password_label.setBounds(120, 10, 80, 25);
        password_field.setBounds(200, 10, 200, 25);
        login_button.setBounds(250, 50, 80, 25);

        add(password_label);
        add(password_field);
        add(login_button);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(600, 300));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void clearFrame() {
        getContentPane().removeAll();
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        new LoginFrame();
    }
}
