import java.io.*;

public class Documento  implements Serializable {
    private static final long serialVersionUID = 1L;

    private String titolo;
    private String autore;
    private int contenuto;
    private String numeroPagine;

    public Documento(String titolo, String autore, int contenuto, String numeroPagine) {
        this.titolo = titolo;
        this.autore = autore;
        this.contenuto = contenuto;
        this.numeroPagine = numeroPagine;
    }

    public void salvaSuFile(String nomeFile) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(nomeFile))) {
            output.writeObject(this);
        } catch (IOException e) {
            System.out.println("Errore durante il salvataggio: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Documento caricaDaFile(String nomeFile) {
        try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(nomeFile))) {
            return(Documento) input.readObject();
        } catch (IOException | ClassNotFoundException e){
            System.out.println("Errore durante il caricamento: " + e.getMessage());
            return null;
        }
    }

    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    public int getContenuto() {
        return contenuto;
    }

    public String getNumeroPagine() {
        return numeroPagine;
    }

    @Override
    public String toString() {
        return "Titolo: " + titolo + "Autore: " + autore + "Contenuto: " + contenuto;
    }


}
