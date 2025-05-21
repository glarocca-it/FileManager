import java.util.Scanner;
import java.io.File;

public class GestoreDocumenti {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        FileManager fm = new FileManager();
        boolean continua = true;

        while(continua) {
            System.out.println("Menu'");
            System.out.println("1. Inserisci nuovo documento");
            System.out.println("2. Cerca e leggi Documento");
            System.out.println("3. Elimina Documento");
            System.out.println("4. Elenco Documenti salvati");
            System.out.println("5. Simula download multipli");
            System.out.println("0. Esci");
            System.out.println("\nScegli tra le opzioni qui presenti. ");

        int scelta = -1;
        try {
            scelta = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Si prega di inserire un numero valido.");
            continue;
            }

        switch (scelta) {
            case 1:
                inserisciDocumento();
                break;
            case 2:
                cercaDocumento();
                break;
            case 3:
                eliminaDocumenti(fm);
                break;
            case 4:
                stampaElenco();
                break;
            case 5:
                simulaDownload();
                break;
            case 0:
                continua = false;
                break;
            default:
                System.out.println("Scelta non valida");
                break;
            }
        }
        scanner.close();
    }

    private static void inserisciDocumento() {
        try {
            System.out.println("Titolo: ");
            String titolo = scanner.nextLine();

            System.out.println("Autore: ");
            String autore = scanner.nextLine();

            System.out.println("Numero di pagine: ");
            int pagine = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Contenuto: ");
            String contenuto = scanner.nextLine();

            Documento doc = new Documento(titolo, autore, pagine, contenuto);
              doc.salvaSuFile(titolo + ".doc");

            System.out.println("Documento salvato con successo");
        } catch(NumberFormatException e) {
            System.out.println("Numero di pagine non valido.");
        }
    }

    private static void cercaDocumento() {
        System.out.println("Inserisci il titolo del documento da cercare: ");
        String titolo = scanner.nextLine();

        Documento doc = Documento.caricaDaFile(titolo + ".doc");
        if(doc != null) {
            System.out.println("Documento trovato:");
        } else {
            System.out.println("Documento non trovato.");
        }
    }

    private static void eliminaDocumenti(FileManager fm) {
        System.out.println("Nome del file da eliminare: ");
        String nome = scanner.nextLine();
        fm.eliminaFile(nome);
    }

    private static void stampaElenco() {
        File dir = new File(".");
        File[] files = dir.listFiles((d, name) -> name.endsWith(".doc"));
        if(files != null && files.length > 0) {
            for (File file : files) {
                System.out.println(file.getName());
            }
        } else {
            System.out.println("Nessun documento trovato.");
        }
    }

    private static void simulaDownload() {
        System.out.println("Numero di download da simulare: ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Numero non valido.");
            return;
        }

        for (int i = 1; i<= n; i++) {
            new Downloader("Download" + i + "txt");
        }
    }

}
