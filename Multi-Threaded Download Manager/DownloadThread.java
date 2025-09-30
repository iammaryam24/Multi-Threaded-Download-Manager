import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;

public class DownloadThread extends Thread {
    private String fileURL;
    private String saveFile;
    private int startByte;
    private int endByte;

    public DownloadThread(String fileURL, String saveFile, int startByte, int endByte) {
        this.fileURL = fileURL;
        this.saveFile = saveFile;
        this.startByte = startByte;
        this.endByte = endByte;
    }

    @Override
    public void run() {
        try {
            URL url = new URL(fileURL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("Range", "bytes=" + startByte + "-" + endByte);

            InputStream input = connection.getInputStream();
            RandomAccessFile output = new RandomAccessFile(saveFile, "rw");
            output.seek(startByte);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }

            output.close();
            input.close();
            connection.disconnect();

            System.out.println("Thread " + this.getId() + " finished downloading.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
