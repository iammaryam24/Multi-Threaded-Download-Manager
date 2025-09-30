import java.net.HttpURLConnection;
import java.net.URL;
import java.io.RandomAccessFile;

public class DownloadManager {
    private String fileURL;
    private String saveFile;
    private int numThreads;

    public DownloadManager(String fileURL, String saveFile, int numThreads) {
        this.fileURL = fileURL;
        this.saveFile = saveFile;
        this.numThreads = numThreads;
    }

    public void downloadFile() {
        try {
            URL url = new URL(fileURL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            int contentLength = connection.getContentLength();
            connection.disconnect();

            System.out.println("File size: " + contentLength + " bytes");

            RandomAccessFile file = new RandomAccessFile(saveFile, "rw");
            file.setLength(contentLength);
            file.close();

            int partSize = contentLength / numThreads;
            DownloadThread[] threads = new DownloadThread[numThreads];

            for (int i = 0; i < numThreads; i++) {
                int start = i * partSize;
                int end = (i == numThreads - 1) ? contentLength - 1 : (start + partSize - 1);
                threads[i] = new DownloadThread(fileURL, saveFile, start, end);
                threads[i].start();
            }

            for (int i = 0; i < numThreads; i++) {
                threads[i].join();
            }

            System.out.println("Download complete!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
