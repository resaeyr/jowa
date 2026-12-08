package LatihanSoal;

import java.util.Scanner;

    public class nilaiUjiCoba {

        // ini buat menghitung rata-rata nilai uji coba
        public  static double hitungRata(int[] hasiluji) {
            int jumlahBerhasil = 0;
            int total = 0;
            for (int i = 0; i < hasiluji.length; i++) {
                if (hasiluji[i] == 0) {
                    continue; // Skip the zero values     
                }
                jumlahBerhasil++;
                total += hasiluji[i];
            }
            int jumlahGagal = hasiluji.length - jumlahBerhasil;
            System.out.println("Jumlah gagal " + jumlahGagal);
            double jumlahRata = (double) total / jumlahBerhasil;
            return jumlahRata;
        }

        // ini buat menentukan status layak atau tidak layak
        public static String tentukanStatus(double rataRata) {
            if (rataRata >= 20) {
                return "LAYAK";
            } else {
                return "TIDAK LAYAK";
            }

        }

        public static void main(String[] args) {
            Scanner zahwa = new Scanner(System.in);
            
            int[] hasiluji = new int[5];
            System.out.println("Masukkan nilai uji coba: ");
            for (int i = 0; i < 5; i++) {
                System.out.print("Nilai uji coba ke-" + (i + 1) + ": ");
                hasiluji[i] = zahwa.nextInt();
            }

            double rataRata = hitungRata(hasiluji);
            System.out.println("Rata-rata nilai uji coba: " + rataRata);
            System.out.println("Status: " + tentukanStatus(rataRata));
        
        
    }
}
    

