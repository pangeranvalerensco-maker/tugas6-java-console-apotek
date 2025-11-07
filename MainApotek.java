import java.util.Scanner;

public class MainApotek {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Apotek apotek = new Apotek();

        while (true) {
            System.out.println("\n===== MENU APOTEK =====");
            System.out.println("1. Tambah Obat");
            System.out.println("2. Lihat Daftar Obat");
            System.out.println("3. Cari Obat");
            System.out.println("4. Ubah Data Obat");
            System.out.println("5. Hapus Obat");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: "); // 

            int pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    System.out.print("Kode Obat     : "); // 
                    String kode = scanner.nextLine();
                    System.out.print("Nama Obat     : "); // 
                    String nama = scanner.nextLine();
                    System.out.print("Kategori      : "); // 
                    String kategori = scanner.nextLine();
                    System.out.print("Deskripsi     : "); // 
                    String deskripsi = scanner.nextLine();
                    System.out.print("Stok          : "); // 
                    int stok = scanner.nextInt();
                    System.out.print("Harga         : "); // 
                    double harga = scanner.nextDouble();
                    scanner.nextLine(); 
                    System.out.print("Nama Supplier : "); // 
                    String namaSup = scanner.nextLine();
                    System.out.print("No. Supplier  : "); // 
                    String noSup = scanner.nextLine();

                    Obat obatBaru = new Obat(kode, nama, kategori, deskripsi, stok, harga, namaSup, noSup);
                    apotek.tambahObat(obatBaru);
                    break;

                case 2: 
                    apotek.tampilSemuaObat();
                    break;

                case 3:
                    System.out.print("Masukkan kode obat yang dicari: "); // 
                    String kodeCari = scanner.nextLine();
                    Obat obatDitemukan = apotek.cariObat(kodeCari);
                    
                    if (obatDitemukan != null) {
                        System.out.println("--- Data Obat Ditemukan ---");
                        obatDitemukan.tampilInfo();
                    } else {
                        System.out.println("Obat dengan kode " + kodeCari + " tidak ditemukan.");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan kode obat yang ingin diubah: "); // 
                    String kodeUbah = scanner.nextLine();
                    Obat obatDiubah = apotek.cariObat(kodeUbah);

                    if (obatDiubah != null) {
                        System.out.println("--- Masukkan Data Baru ---");
                        System.out.print("Nama baru     : "); // 
                        obatDiubah.setNamaObat(scanner.nextLine());
                        System.out.print("Kategori baru : "); // 
                        obatDiubah.setKategori(scanner.nextLine());
                        System.out.print("Deskripsi baru: "); // 
                        obatDiubah.setDeskripsi(scanner.nextLine());
                        System.out.print("Stok baru     : "); // 
                        obatDiubah.setStok(scanner.nextInt());
                        System.out.print("Harga baru    : "); // 
                        obatDiubah.setHarga(scanner.nextDouble());
                        scanner.nextLine();
                        System.out.print("Nama Supplier baru: "); // 
                        obatDiubah.setNamaSupplier(scanner.nextLine());
                        System.out.print("Nomor Supplier baru: "); // 
                        obatDiubah.setNoSupplier(scanner.nextLine());

                        System.out.println("Data obat berhasil diperbarui!"); // 
                    } else {
                        System.out.println("Obat dengan kode " + kodeUbah + " tidak ditemukan.");
                    }
                    break;

                case 5:
                    System.out.print("Masukkan kode obat yang ingin dihapus: "); // 
                    String kodeHapus = scanner.nextLine();
                    boolean berhasilHapus = apotek.hapusObat(kodeHapus);

                    if (berhasilHapus) {
                        System.out.println("Obat berhasil dihapus!"); // 
                    } else {
                        System.out.println("Obat dengan kode " + kodeHapus + " tidak ditemukan.");
                    }
                    break;

                case 6:
                    System.out.println("Terima kasih! Program selesai.");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }
}