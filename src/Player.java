
import java.io.BufferedReader;

import java.io.FileReader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Player {

    public String name;
    public  int score;



//	public static String svuota_ordina_stampa() {
//		StringBuilder content = new StringBuilder();
//		ScoreBoard.svuota_file("scoreboard.txt");
//		 Player.ordina_array(players_list);
//			ScoreBoard.Stampa_Array_File(players_list, "scoreboard.txt");
//	return content.toString();
//	}

    //metodo per ordinare la classifica dal punteggio piu' alto al piu' basso
    //selectionsort
    public static void ordina_array(List<Player> list) {
        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            int indice_massimo = i;

            for (int j = i + 1; j < n; j++) {
                if (list.get(j).score > list.get(indice_massimo).score) {
                    indice_massimo = j;
                }
            }

            if (indice_massimo != i) {
                Player temp = list.get(i);
                list.set(i, list.get(indice_massimo));
                list.set(indice_massimo, temp);
            }
        }
    }

    public Player(String name, int score) {

        this.name = name;
        this.score = score;
    }

    public static String Salvataggio_Lista(List<Player> players_list, String fileName) {
        StringBuilder content = new StringBuilder();

        //leggo il file
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line);

                content.append(System.lineSeparator());

                //divido la riga letta in due parti divise dallo spazio, la prima sarà name e la seconda sarà score
                String[] parts = line.split(" "); //il carattere che utilizzo come divisore sarà lo spazio

                if (parts.length >= 2) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);

                    Player player = new Player(name, score);
                    players_list.add(player);
                }
            }
        } catch (IOException e) {
            System.out.println("Errore durante la lettura del file: " + e.getMessage());
        }


        for(int i=0;i<players_list.size();i++) {

            System.out.println("Nome: " + players_list.get(i).name);
            System.out.println("Punteggio: " + players_list.get(i).score);
            System.out.println();
        }





        return content.toString();
    }





    public static List<Player> players_list = new ArrayList<Player>();

    public static void main(String[] args) {

        Salvataggio_Lista(players_list, "scoreboard.txt");
        ordina_array(players_list);
        ScoreBoard.Stampa_Array_File(players_list, "scoreboard.txt");
        for(int i=0;i<players_list.size();i++) {

            System.out.println("Nome: " + players_list.get(i).name);
            System.out.println("Punteggio: " + players_list.get(i).score);
            System.out.println();
        }



    }
}
