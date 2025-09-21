import java.util.ArrayList;
import java.util.List;

public class AnimateLyrics {

    // Fungsi untuk animasi teks huruf per huruf
    public static void animateText(String text, double delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            System.out.flush();
            try {
                Thread.sleep((long)(delay * 1000)); // delay dalam ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println();
    }

    // Fungsi untuk menampilkan lyric dengan jeda tertentu
    public static void singLyric(String lyric, double startDelay, double speed) {
        try {
            Thread.sleep((long)(startDelay * 1000)); // jeda sebelum mulai lyric
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        animateText(lyric, speed);
    }

    public static void main(String[] args) {
        // Lirik lagu dan speed tiap huruf
        String[][] lyrics = {
            {"Just trust me, you'll be fine", "0.09"},
            {"And when I'm back in Chicago, I feel it", "0.09"},
            {"Another version of me, I was in it", "0.09"},
            {"I wave goodbye to the end of beginning", "0.08"},
            {"Goodbye, goodbye, goodbye, goodbye", "0.1"}
        };

        // Delay mulai tiap lyric
        double[] delays = {0.0, 5.0, 11.0, 17.0, 20.8};

        // Simpan thread-thread
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < lyrics.length; i++) {
            String lyric = lyrics[i][0];
            double speed = Double.parseDouble(lyrics[i][1]);
            double startDelay = delays[i];

            Thread t = new Thread(() -> singLyric(lyric, startDelay, speed));
            threads.add(t);
            t.start();
        }

        // Tunggu semua thread selesai
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}