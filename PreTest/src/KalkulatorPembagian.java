import java.util.*;

public class KalkulatorPembagian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Masukkan angka pembilang : ");
            int pembilang = input.nextInt();

            System.out.print("Masukkan angka penyebut  : ");
            int penyebut = input.nextInt();

            int hasil = pembilang / penyebut;

            System.out.println("Hasil pembagian = " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Error: Penyebut tidak boleh 0!");
            System.out.println("Pesan Exception: " + e);
        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka!");
        } finally {
        input.close();
        System.out.println("Proses kalkulasi selesai dan resource memori telah dibersihkan.");
        }
        
    }
}