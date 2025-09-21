public class TanteCulikAkuDong {

    // Fungsi untuk animasi teks huruf per huruf
    public static void animateText(String text, double delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            System.out.flush();
            try {
                Thread.sleep((long)(delay * 1000)); // konversi detik ke ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String[][] lyrics = {
            {"Sudah terbiasa terjadi tante...", "0.1"},
            {"Teman datang ketika lagi butuh saja...", "0.1"},
            {"Coba kalau lagi susah...", "0.11"},
            {"Mereka semua menghilaaaaaanggggg...", "0.1"},
            {"Apakah spek standar seperti ini yang para pemirsa inginkan...", "0.1"},
            {"Tanteeeeeeeee...", "0.08"}
        };

        double[] delays = {0.3, 0.3, 0.4, 0.3, 0.5, 0.3};

        System.out.println("\n~ Tante Culik Aku Dong ~");
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (int i = 0; i < lyrics.length; i++) {
            String lyric = lyrics[i][0];
            double speed = Double.parseDouble(lyrics[i][1]);
            double startDelay = delays[i];

            try {
                Thread.sleep((long)(startDelay * 1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            animateText(lyric, speed);
        }
    }
}
