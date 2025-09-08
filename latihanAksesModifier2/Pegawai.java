public class Pegawai {
    public String nama;
    protected String idPegawai;
    private double gajiPokok;

    public Pegawai(String nama, String idPegawai, double gajiPokok) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.gajiPokok = gajiPokok;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("ID Pegawai: " + idPegawai);
        System.out.println("Gaji Pokok: " + gajiPokok);
    }
}