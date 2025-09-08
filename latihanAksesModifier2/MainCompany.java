import java.util.Scanner;

public class MainCompany {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama Pegawai: ");
        String nama = input.nextLine();

        System.out.print("ID Pegawai: ");
        String id = input.nextLine();

        System.out.print("Gaji Pokok: ");
        double gaji = input.nextDouble();
        input.nextLine();

        System.out.print("Apakah pegawai ini seorang Manajer? (y/n): ");
        String isManajer = input.nextLine();

        Pegawai pegawai;

        if (isManajer.equalsIgnoreCase("y")) {
            System.out.print("Divisi: ");
            String divisi = input.nextLine();
            pegawai = new Manajer(nama, id, gaji, divisi);
        } else {
            pegawai = new Pegawai(nama, id, gaji);
        }

        System.out.println("\n=== DATA PEGAWAI ===");
        pegawai.tampilkanData();

        input.close();
    }
}