import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] hargaMenu = new int[3];
        for (int i = 0; i < 4; i++) {
            try {
                System.out.print("Masukkan harga untuk menu ke-" + (i + 1) + ": ");
                hargaMenu[i] = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harga harus berupa angka!");
                scanner.next(); // Membersihkan input yang salah
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Kapasitas memori harga sudah penuh!");
            }
        }
        Pelanggan pelanggan = new Pelanggan("Zakia", 21);
        try {
            System.out.println("Mencoba mendaftar member dengan umur " + pelanggan.umur);
            pelanggan.daftarMember();
        } catch (IllegalArgumentException e) {
            System.out.println("Tertangkap: " + e.getMessage());
        }
        try {
            System.out.println("\nMencoba memesan 10 gelas kopi");
            pelanggan.pesanKopi(10);
        } catch (KopiHabisException e) {
            System.out.println("Tertangkap: " + e.getMessage());
        }
        MesinKasir kasir = new MesinKasir();
        try {
            System.out.println("Total Rp 50.000, uang dibayar Rp 30.000");
            kasir.bayar(50000, 30000);
        } catch (UangKurangException e) {
            System.out.println("Tertangkap: " + e.getMessage());
        }
        try {
            System.out.println("\nMencetak struk dengan status printer 'false'");
            kasir.cetakStruk(false);
        } catch (Exception e) {
            System.out.println("Tertangkap: " + e.getMessage());
        } finally {
            System.out.println("\nTerima kasih telah berkunjung ke Cafe Java Bean. Program kasir ditutup.");
        }

        scanner.close();
    }
}