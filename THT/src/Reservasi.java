import java.util.*;

public class Reservasi {
    ArrayList<KeretaApi> daftar = new ArrayList<>();
    public Reservasi() {
        daftar.add(new KeretaApi("K01", "Argo Bromo", "JKT - SBY", 50));
        daftar.add(new KeretaApi("K02", "Parahyangan", "JKT - BDG", 15));
    }
    public void tampilkanJadwal(){
        for (KeretaApi k : daftar) {
            System.out.println(k);
        }
    }
    public void pesenTiket(String kodeKereta, String nik, String namaPenumpang, int jumlah)throws DataPenumpangTidakValidException, TiketHabisException, RuteTidakDitemukanException {
        if (nik.length() != 16 ){
            throw new DataPenumpangTidakValidException("NIK harus 16  karakter");
        }
        for(char c : nik.toCharArray()){
            if (!Character.isDigit(c)){
                throw new DataPenumpangTidakValidException("NIK harus berupa angka");
            }
        }
        KeretaApi keretaPilihan = null;
        for (KeretaApi k : daftar) {
            if (k.kodeKereta.equals(kodeKereta)) {
                keretaPilihan = k;
                break;
            }
        }
        if (keretaPilihan == null) {
            throw new RuteTidakDitemukanException("Rute tidak ditemukan");
        }
        if (keretaPilihan.sisaKursi < jumlah){
            throw new TiketHabisException(keretaPilihan.namaKereta, keretaPilihan.sisaKursi);
        }
        keretaPilihan.sisaKursi -= jumlah;
        System.out.println("\n==== Pemesanan Tiket Berhasil ====");
        System.out.println("Nama: " + namaPenumpang);
        System.out.println("NIK: " + nik);
        System.out.println("Kereta " + keretaPilihan.namaKereta + ": " + keretaPilihan.rutePerjalanan);
        System.out.println("Jumlah Tiket: " + jumlah);
    }
}
