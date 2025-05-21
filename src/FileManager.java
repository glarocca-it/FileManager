import java.io.*;

public class FileManager {

    public String scriviSuFile(String nomeFile, String contenuto) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeFile))) {
            writer.write(contenuto);
        } catch (IOException e) {
            System.out.println("Errore nella scrittura del file: " + e.getMessage());
            return "Scrittura fallita.";
        }
        System.out.println("Scrittura completata.");
        return "Scrittura riuscita.";
    }

    public String leggiDaFile(String nomeFile) {
        StringBuilder st = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                st.append(linea).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Errore nella lettura del file: " + e.getMessage());
            return "Lettura fallita.";
        }
        return st.toString();
    }

    public void copiaFile(String sorgente, String destinazione) {
        try (
                BufferedInputStream input = new BufferedInputStream(new FileInputStream(sorgente));
                BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(destinazione))
        ) {
            byte[] buffer = new byte[1024];
            int lunghezza;
            while ((lunghezza = input.read(buffer)) != -1) {
                output.write(buffer, 0, lunghezza);
            }
        } catch (IOException e) {
            System.out.println("Errore durante la copia del file: " + e.getMessage());
        }
    }
    public void eliminaFile(String nomeFile) {
        File file = new File(nomeFile);
        if(file.delete()) {
            System.out.print("File eliminato con successo");
        } else {
            System.out.print("Impossibile eliminare il file");
        }
    }

    @Deprecated
    public void stampaFile(String nomeFile) {
        System.out.print(leggiDaFile(nomeFile));
    }

}

