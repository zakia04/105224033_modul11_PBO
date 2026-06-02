public class AkunBank {
    private String nomorRekening;
    private double saldo;
    private double totalTransferToday;
    public AkunBank(String nomorRekening, double saldo) {
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
        this.totalTransferToday = 0;
    }
    public void terimaDana(double nominal) {
        this.saldo += nominal;
    }
    public void tarikTunai(double nominal) throws SaldoTidakMencukupiException {
        System.out.println("Memproses tarik tunai: Rp " + nominal);
        if (nominal > saldo) {
            double kekurangan = nominal - saldo;
            throw new SaldoTidakMencukupiException("Transaksi Gagal: Saldo Anda tidak mencukupi untuk penarikan ini.", kekurangan);
        }
        saldo -= nominal;
        System.out.println("[Sukses] Tarik tunai berhasil. Sisa saldo: Rp " + saldo);
    }
    public void transfer(AkunBank tujuan, double nominal) throws SaldoTidakMencukupiException, BatasTransferHarianException {
        System.out.println("Memproses transfer: Rp " + nominal + " ke rekening " + tujuan.nomorRekening);
        if (totalTransferToday + nominal > 10000000) {
            throw new BatasTransferHarianException("Transaksi Gagal: Akumulasi transfer melampaui limit harian (Rp 10.000.000)");
        }
        if (nominal > saldo) {
            double kekurangan = nominal - saldo;
            throw new SaldoTidakMencukupiException("Transaksi Gagal: Saldo Anda tidak mencukupi untuk transfer ini", kekurangan);
        }
        saldo -= nominal;
        totalTransferToday += nominal;
        tujuan.terimaDana(nominal);
        System.out.println("[Sukses] Transfer berhasil. Sisa saldo: Rp " + saldo);
    }
}

