import java.util.ArrayList;

public class Apotek {

    private ArrayList<Obat> daftarObat;

    public Apotek() {
        daftarObat = new ArrayList<Obat>();
    }

    public void tambahObat(Obat obat) {
        daftarObat.add(obat);
        System.out.println("Obat berhasil ditambahkan!"); // 
    }

    public void tampilSemuaObat() {
        if (daftarObat.isEmpty()) {
            System.out.println("Belum ada data obat yang ditambahkan.");
        } else {
            System.out.println("===== DAFTAR OBAT ====="); // 
            for (Obat obat : daftarObat) {
                obat.tampilInfo();
            }
        }
    }

    public Obat cariObat(String kodeObat) {
        for (Obat obat : daftarObat) {
            if (obat.getKodeObat().equals(kodeObat)) {
                return obat;
            }
        }
        return null;
    }
    public boolean hapusObat(String kodeObat) {
        Obat obatDihapus = cariObat(kodeObat);
        if (obatDihapus != null) {
            daftarObat.remove(obatDihapus);
            return true;
        }
        return false;
    }
}