public class Main {
    public static void main(String[] args) {
        String fileURL = "https://speed.hetzner.de/100MB.bin"; // Example file
        String saveFile = "downloaded_file.bin";

        DownloadManager manager = new DownloadManager(fileURL, saveFile, 4); // 4 threads
        manager.downloadFile();
    }
}
