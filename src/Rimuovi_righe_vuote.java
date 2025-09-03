import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Rimuovi_righe_vuote{


    //rimuove le righe vuote del file scoreboard e riordina l'array, che così è pronto
    //per essere stampato tramite il pulsante score
    public static void Rimuovi_righe_vuote(String filename) {



        try {
            File classifica = new File(filename);
            File tempFile = new File("temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(classifica));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().length() > 0) {
                    writer.write(line);
                    writer.newLine();
                }

            }


            reader.close();
            writer.close();

            if (classifica.delete()) {
                if (!tempFile.renameTo(classifica)) {
                    System.out.println("Errore durante il rinominamento del file temporaneo.");
                }
            } else {
                System.out.println("Errore durante l'eliminazione del file originale.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String filename = "scoreboard.txt";
        Rimuovi_righe_vuote(filename);
    }
}
