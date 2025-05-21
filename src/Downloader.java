public class Downloader extends Thread{

    private String nomeFile;

    public Downloader(String nomeFile) {
        this.nomeFile = nomeFile;
    }

    @Override
    public void run() {
        FileManager fm = new FileManager();
        fm.scriviSuFile(nomeFile, "Download completato!");
        System.out.println("Download terminato per: " + nomeFile);
    }
}
