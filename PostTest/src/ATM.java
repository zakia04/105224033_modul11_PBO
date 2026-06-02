public class ATM {
    public static void main(String[] args) {
        System.out.println("=== SISTEM MANAJEMEN ATM DIGITAL ===");
        AkunBank akunNasabah = new AkunBank("123456789", 5000000.0);
        AkunBank akunTujuan = new AkunBank("987654321", 0.0);
        try {
            akunNasabah.tarikTunai(5000000.0); 
            akunNasabah.transfer(akunTujuan, 12000000.0); 
        } 
        catch (BatasTransferHarianException e) {
            System.out.println("\nError Limit Transfer");
            System.out.println(e.getMessage());
        } 
        catch (SaldoTidakMencukupiException e) {
            System.out.println("\nError Saldo");
            System.out.println(e.getMessage());
            System.out.println("Kekurangan nominal Anda: Rp " + e.getKekurangan());
        } 
        catch (Exception e) {
            System.out.println("\nError Sistem");
            System.out.println("Terjadi kesalahan sistem: " + e.getMessage());
        } 
        finally {
            System.out.println("Sesi transaksi ATM Anda telah diakhiri. Kartu dikeluarkan otomatis.");
        }
    }
}