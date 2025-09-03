import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.net.URI;


import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class Easter_Egg {

    public Easter_Egg() {

        JFrame frame = new JFrame("");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel pannello = new JPanel(new BorderLayout());


        JLabel Label = new JLabel("COMPLIMENTI, hai completato l'easter egg! Ecco il tuo premio!");
        pannello.add(Label, BorderLayout.NORTH);

        JLabel linkLabel = new JLabel("                                                    Premi Qui");

        linkLabel.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                try {
                    Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=dQw4w9WgXcQ"));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }


            public void mouseEntered(MouseEvent e) {
                linkLabel.setForeground(Color.red);
            }


            public void mouseExited(MouseEvent e) {
                linkLabel.setForeground(Color.BLACK);
            }
        });
        pannello.add(linkLabel, BorderLayout.CENTER);


        frame.setContentPane(pannello);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);

    }

    public static void main(String[] args) {



    }
}
