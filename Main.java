import java.util.*;

abstract class Kue {
    String nama;
    double harga;

    Kue(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    abstract double hitungHarga();

    public String toString() {
        return nama + " | harga: " + harga;
    }
}

class KuePesanan extends Kue {
    double berat;

    KuePesanan(String nama, double harga, double berat) {
        super(nama, harga);
        this.berat = berat;
    }

    double hitungHarga() {
        return harga * berat;
    }

    public String toString() {
        return "KuePesanan -> " + super.toString() + " | berat: " + berat;
    }
}

class KueJadi extends Kue {
    double jumlah;

    KueJadi(String nama, double harga, double jumlah) {
        super(nama, harga);
        this.jumlah = jumlah;
    }

    double hitungHarga() {
        return harga * jumlah * 2;
    }

    public String toString() {
        return "KueJadi -> " + super.toString() + " | jumlah: " + jumlah;
    }
}

public class Main {
    public static void main(String[] args) {

        Kue[] kue = new Kue[20];

        // isi data (bebas, yang penting campuran)
        kue[0] = new KuePesanan("Brownies", 20000, 2);
        kue[1] = new KueJadi("Donat", 5000, 10);
        kue[2] = new KuePesanan("Lapis", 15000, 1.5);
        kue[3] = new KueJadi("Klepon", 3000, 20);
        kue[4] = new KuePesanan("Cake", 25000, 1);
        kue[5] = new KueJadi("Roti", 4000, 15);
        kue[6] = new KuePesanan("Tart", 30000, 2);
        kue[7] = new KueJadi("Sus", 2000, 25);
        kue[8] = new KuePesanan("Bolu", 18000, 1.2);
        kue[9] = new KueJadi("Onde", 3500, 12);

        kue[10] = new KuePesanan("CheeseCake", 28000, 1.5);
        kue[11] = new KueJadi("Pie", 6000, 10);
        kue[12] = new KuePesanan("Pancake", 10000, 2);
        kue[13] = new KueJadi("Cookies", 2000, 30);
        kue[14] = new KuePesanan("Cupcake", 12000, 1.8);
        kue[15] = new KueJadi("Macaron", 8000, 8);
        kue[16] = new KuePesanan("Chiffon", 22000, 1.3);
        kue[17] = new KueJadi("BrownieBites", 3000, 20);
        kue[18] = new KuePesanan("RedVelvet", 27000, 1.7);
        kue[19] = new KueJadi("Croissant", 7000, 9);

        System.out.println("=== Semua Kue ===");
        for (Kue k : kue) {
            System.out.println(k);
        }

        double totalSemua = 0;

        double totalPesanan = 0;
        double totalBerat = 0;

        double totalJadi = 0;
        double totalJumlah = 0;

        Kue kueTermahal = kue[0];

        for (Kue k : kue) {

            double hargaAkhir = k.hitungHarga();
            totalSemua += hargaAkhir;

            if (k instanceof KuePesanan) {
                KuePesanan kp = (KuePesanan) k;
                totalPesanan += hargaAkhir;
                totalBerat += kp.berat;
            }

            if (k instanceof KueJadi) {
                KueJadi kj = (KueJadi) k;
                totalJadi += hargaAkhir;
                totalJumlah += kj.jumlah;
            }

            if (hargaAkhir > kueTermahal.hitungHarga()) {
                kueTermahal = k;
            }
        }

        System.out.println("\nTotal semua harga: " + totalSemua);

        System.out.println("\nTotal KuePesanan:");
        System.out.println("Total harga: " + totalPesanan);
        System.out.println("Total berat: " + totalBerat);

        System.out.println("\nTotal KueJadi:");
        System.out.println("Total harga: " + totalJadi);
        System.out.println("Total jumlah: " + totalJumlah);

        System.out.println("\nKue dengan harga terbesar:");
        System.out.println(kueTermahal + " | total: " + kueTermahal.hitungHarga());
    }
}