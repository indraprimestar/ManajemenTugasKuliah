import java.time.LocalDate;

/**
 * Tugas — class induk (parent/abstract) untuk data tugas kuliah.
 * Menyimpan data umum: judul, deskripsi, deadline, status selesai.
 */
public abstract class Tugas {
    private String judul;
    private String deskripsi;
    private LocalDate deadline;
    private boolean selesai;

    // Constructor: dipanggil saat objek Tugas (lewat subclass) dibuat
    public Tugas(String judul, String deskripsi, LocalDate deadline) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.deadline = deadline;
        this.selesai = false; // default belum selesai
    }

    // ===== GETTER: mengambil nilai field private dari luar class =====
    public String getJudul() {
        return judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public boolean isSelesai() {
        return selesai;
    }

    // Mengubah status tugas menjadi selesai
    public void tandaiSelesai() {
        this.selesai = true;
    }

    // abstract: WAJIB diisi/di-override oleh subclass (TugasKuliah)
    public abstract String getPrioritas();

    /**
     * Menampilkan info tugas dalam bentuk teks siap cetak ke layar.
     */
    public String tampilkanInfo() {
        String status = selesai ? "[SELESAI]" : "[BELUM]";
        return status + " Prioritas:" + getPrioritas() + " | " + judul
                + " - " + deskripsi + " | Deadline: " + deadline;
    }

    /**
     * Mengubah data menjadi 1 baris teks untuk disimpan ke file.
     * Format: judul|deskripsi|deadline|selesai
     */
    public String toFileFormat() {
        return judul + "|" + deskripsi + "|" + deadline + "|" + selesai;
    }
}
