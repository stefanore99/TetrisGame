import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

class InputPanel extends JPanel {
    private JLabel myLabel1;
    private JTextField campo_di_testo;
    private JButton close;
    private JButton aggiorna;
    private JButton menu;
    private ArrayList<Player> players_list; // Assicurati che sia inizializzato in qualche parte
    private int score = TetrisGame.score;

    public InputPanel(ArrayList<Player> players_list) {
        this.players_list = players_list; // Inizializza la lista dei giocatori
        setLayout(new BorderLayout());

        JLabel label3 = new JLabel("Your score is: " + score);
        label3.setHorizontalAlignment(JLabel.CENTER);
        add(label3, BorderLayout.NORTH);

        myLabel1 = new JLabel("Player Name:");
        campo_di_testo = new JTextField(16);

        JPanel inputPanel = new JPanel();
        inputPanel.add(myLabel1);
        inputPanel.add(campo_di_testo);

        add(inputPanel, BorderLayout.CENTER);

        close = new JButton("Conferma");
        close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                String player_name = campo_di_testo.getText(); // Usa String con la S maiuscola

                boolean playerExists = false;

                for (Player player : players_list) {
                    if (player.name.equals(player_name)) {
                        playerExists = true;
                        break;
                    }
                }

                if (playerExists) {
                    // Giocatore già esistente
                    JPanel actionPanel = new JPanel();
                    actionPanel.setLayout(new BorderLayout());

                    aggiorna = new JButton("Aggiorna");
                    menu = new JButton("Menù");

                    actionPanel.add(aggiorna, BorderLayout.WEST);
                    actionPanel.add(menu, BorderLayout.EAST);

                    JLabel errorLabel = new JLabel("Giocatore già esistente! Riprova o aggiorna esistente:");
                    errorLabel.setHorizontalAlignment(JLabel.CENTER);

                    add(errorLabel, BorderLayout.SOUTH);
                    add(actionPanel, BorderLayout.SOUTH);

                    JFrame errorFrame = new JFrame();
                    errorFrame.setSize(800, 550);
                    errorFrame.setLocationRelativeTo(null);
                    errorFrame.setResizable(false);
                    errorFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    errorFrame.setVisible(true);

                    aggiorna.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            // Logica per aggiornare il giocatore esistente
                        }
                    });

                    menu.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            Window window = SwingUtilities.windowForComponent(menu);
                            if (window != null) {
                                window.dispose();
                            }
                        }
                    });
                } else {
                    // Nuovo giocatore
                    JLabel successLabel = new JLabel("Giocatore correttamente registrato!");
                    successLabel.setHorizontalAlignment(JLabel.CENTER);
                    add(successLabel, BorderLayout.SOUTH);

                    // Logica per aggiungere il nuovo giocatore
                }
            }
        });

        add(close, BorderLayout.SOUTH);
    }
}
