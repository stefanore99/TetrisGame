import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.List;
import java.util.Scanner;

public class ScoreBoard  extends TetrisGame{


    public ScoreBoard(String title, int rows, int cols, int size) {
        super(title, rows, cols, size);

    }



    public static String Genera_Classifica(String player, int punteggio) {

        String score = ("Player: " + player + " Score:  " + punteggio);
        return score;

    }

    public static void Stampa_Array_File(List<Player> players_list, String Filename)  {

        String filename = "scoreboard.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Player player : players_list) {
                String line = player.name + " " + player.score;
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Scrittura completata correttamente nel file: " + filename);
        } catch (IOException e) {
            System.err.println("Errore durante la scrittura del file: " + e.getMessage());
        }
    }

    public static String File_Classifica(String player, int punteggio) {

        String score = (player + " " + punteggio);

        String fileName = "scoreboard.txt";


        writeFile(fileName, score);

        return score;


    }


    public static void main(String[] args) {
        String fileName = "scoreboard.txt";



        // Leggi il contenuto del file di testo
        String fileContent = readFile(fileName);
        System.out.println("Contenuto del file: ");
        System.out.println(fileContent);

        Scanner scanner = new Scanner(System.in);
        //System.out.print("Inserisci il testo da scrivere nel file: ");
        String textToWrite = Genera_Classifica(player_name, score) ;

        // Scrivi il testo nel file
        writeFile(fileName, textToWrite);
        //System.out.println("Testo scritto nel file.");

        scanner.close();

    }



    public static String readFile(String fileName) {
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
                content.append(System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Errore durante la lettura del file: " + e.getMessage());
        }

        return content.toString();
    }


    public static String leggi_primi10(String fileName) {
        StringBuilder content = new StringBuilder();
        int contatore=0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            //a differenza del metodo precedente, inserisco anche un contatore per stampare solamente i primi 10 della classfica
            while ((line = reader.readLine()) != null && contatore<10) {
                content.append(line);
                content.append(System.lineSeparator());
                contatore++;
            }
        } catch (IOException e) {
            System.out.println("Errore durante la lettura del file: " + e.getMessage());
        }

        return content.toString();
    }

    public static void svuota_file(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("");
            writer.close();
        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del file: " + e.getMessage());
        }
    }

    public static void writeFile(String fileName, String textToWrite) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(textToWrite);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del file: " + e.getMessage());
        }
    }
}
