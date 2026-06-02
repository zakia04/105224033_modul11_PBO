class Pelanggan {
    String nama;
    int umur;
    int stokKopi = 5;
    Pelanggan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }
    public void daftarMember() {
        if (umur < 17) {
            throw new IllegalArgumentException("Maaf, umur Anda belum mencukupi untuk menjadi Member VIP");
        }
        System.out.println("Berhasil! Anda kini terdaftar sebagai Member VIP.");
    }

    public void pesanKopi(int jumlahPesanan) {
        if (jumlahPesanan > stokKopi) {
            throw new KopiHabisException("Pesanan gagal! Stok kopi tidak mencukupi.");
        }
        stokKopi -= jumlahPesanan;
        System.out.println("Berhasil memesan " + jumlahPesanan + " gelas kopi. Sisa stok: " + stokKopi);
    }
}