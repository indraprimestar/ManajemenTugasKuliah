import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * ManajemenTugas — mengelola kumpulan (List) objek TugasKuliah:
 * tambah, hapus, tampilkan, simpan ke file, dan load dari file.
 */
public class ManajemenTugas {
    private List<Tugas> daftarTugas;                    // wadah menyimpan semua tugas
    private static final String FILE_PATH = "data_tugas.txt"; // nama file penyimpanan

    // Constructor: dijalankan sekali saat ManajemenTugas dibuat
    public ManajemenTugas() {
        daftarTugas = new ArrayList<>();
        muatDariFile(); // otomatis baca data lama (kalau ada) saat program mulai
    }

    // Menambahkan tugas baru ke list, lalu simpan ke file
    public void tambahTugas(Tugas tugas) {
        daftarTugas.add(tugas);
        simpanKeFile();
        System.out.println(">> Tugas \"" + tugas.getJudul() + "\" berhasil ditambahkan.");
    }

    // Menghapus tugas berdasarkan nomor urut yang tampil di layar (mulai dari 1)
    public void hapusTugas(int nomor) {
        if (nomor < 1 || nomor > daftarTugas.size()) {
            System.out.println(">> Nomor tugas tidak valid.");
            return;
        }
        Tugas dihapus = daftarTugas.remove(nomor - 1); // index array mulai dari 0
        simpanKeFile();
        System.out.println(">> Tugas \"" + dihapus.getJudul() + "\" berhasil dihapus.");
    }

    // Menandai tugas sebagai selesai berdasarkan nomor urut
    public void tandaiSelesai(int nomor) {
        if (nomor < 1 || nomor > daftarTugas.size()) {
            System.out.println(">> Nomor tugas tidak valid.");
            return;
        }
        daftarTugas.get(nomor - 1).tandaiSelesai();
        simpanKeFile();
        System.out.println(">> Tugas ditandai selesai.");
    }

    // Menampilkan semua tugas, diurutkan otomatis dari deadline paling dekat
    public void tampilkanSemua() {
        if (daftarTugas.isEmpty()) {
            System.out.println(">> Belum ada tugas. Yuk tambahkan tugas pertamamu!");
            return;
        }

        List<Tugas> hasilSort = new ArrayList<>(daftarTugas);
        // Comparator.comparing mengurutkan berdasarkan hasil getDeadline()
        hasilSort.sort(Comparator.comparing(Tugas::getDeadline));

        System.out.println("================= DAFTAR TUGAS KULIAH =================");
        for (int i = 0; i < hasilSort.size(); i++) {
            System.out.println((i + 1) + ". " + hasilSort.get(i).tampilkanInfo());
        }
        System.out.println("=========================================================");
    }

    // Menampilkan hanya tugas yang belum selesai
    public void tampilkanBelumSelesai() {
        System.out.println("============ TUGAS BELUM SELESAI ============");
        int counter = 1;
        for (Tugas t : daftarTugas) {
            if (!t.isSelesai()) {
                System.out.println(counter + ". " + t.tampilkanInfo());
                counter++;
            }
        }
        System.out.println("================================================");
    }

    // Menulis seluruh daftar tugas ke file teks, supaya data tidak hilang saat ditutup
    private void simpanKeFile() {
        // try-with-resources: writer otomatis ditutup setelah selesai, walau terjadi error
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Tugas t : daftarTugas) {
                writer.println(t.toFileFormat());
            }
        } catch (IOException e) {
            System.out.println(">> Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Membaca file data_tugas.txt saat program dijalankan, lalu bikin ulang objeknya
    private void muatDariFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return; // kalau file belum ada, lewati (masih fresh)

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] bagian = line.split("\\|"); // pisah teks berdasarkan tanda "|"
                if (bagian.length < 4) continue;

                String judul = bagian[0];
                String deskripsi = bagian[1];
                LocalDate deadline = LocalDate.parse(bagian[2]);
                boolean selesai = Boolean.parseBoolean(bagian[3]);

                Tugas tugasBaru = new TugasKuliah(judul, deskripsi, deadline);
                if (selesai) tugasBaru.tandaiSelesai();
                daftarTugas.add(tugasBaru);
            }
        } catch (IOException e) {
            System.out.println(">> Gagal memuat data: " + e.getMessage());
        }
    }

    public int getJumlahTugas() {
        return daftarTugas.size();
    }
}
