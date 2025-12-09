public class Main {

    public static void main(String[] args) {

        System.out.println("===== HANDS-ON 3 =====");
        HandsOn3.run();

        System.out.println("\n===== HANDS-ON 4 =====");
        HandsOn4.run();
    }

    // ==========================
    //        HANDS-ON 3
    // ==========================
    static class HandsOn3 {

        public static void run() {

            String[] categorias = {"CARRO", "AVION", "TREN", "BARCO"};
            int[] frecuencias = {15, 10, 4, 11};

            int n = 0;
            for (int f : frecuencias) n += f;

            System.out.println("Categoría\tfr\tfr%");
            for (int i = 0; i < categorias.length; i++) {
                double fr = (double) frecuencias[i] / n;
                System.out.println(categorias[i] + "\t\t" + frecuencias[i] +
                        "\t" + String.format("%.2f", fr * 100) + "%");
            }

            System.out.println("TOTAL = " + n);
        }
    }

    // ==========================
    //        HANDS-ON 4
    // ==========================
    static class HandsOn4 {

        public static void run() {

            double[] dataset = {
                25,12,44,30,28,55,37,60,62,70,
                58,21,29,35,41,50,67,45,32,34,
                39,57,48,52,33,31,22,26,36,40,49
            };

            int n = dataset.length;
            int k = 6;

            double min = dataset[0], max = dataset[0];
            for (double v : dataset) {
                if (v < min) min = v;
                if (v > max) max = v;
            }

            double range = max - min;
            double width = Math.ceil(range / k);

            int[] freq = new int[k];
            double[] lower = new double[k];
            double[] upper = new double[k];
            double[] xc = new double[k];

            for (int i = 0; i < k; i++) {
                lower[i] = min + i * width;
                upper[i] = lower[i] + width - 1;
            }

            for (double value : dataset) {
                for (int i = 0; i < k; i++) {
                    if (value >= lower[i] && value <= upper[i]) {
                        freq[i]++;
                        break;
                    }
                }
            }

            System.out.println("Clase\tLinf\tLsup\tFreq\tXc\tFa\tFrA");

            int Fa = 0;
            for (int i = 0; i < k; i++) {
                xc[i] = (lower[i] + upper[i]) / 2;
                Fa += freq[i];
                double FrA = (double) Fa / n;

                System.out.println((i+1) + "\t" + lower[i] + "\t" +
                        upper[i] + "\t" + freq[i] + "\t" +
                        xc[i] + "\t" + Fa + "\t" +
                        String.format("%.4f", FrA));
            }
        }
    }
}
