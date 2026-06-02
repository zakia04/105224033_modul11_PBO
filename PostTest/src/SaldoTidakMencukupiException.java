class SaldoTidakMencukupiException extends Exception {
    private double kekurangan;
    public SaldoTidakMencukupiException(String message, double kekurangan) {
        super(message);
        this.kekurangan = kekurangan;
    }
    public double getKekurangan() {
        return kekurangan;
    }
}
