import java.time.LocalDate;

/**
 * TugasKuliah — subclass dari Tugas (INHERITANCE / pewarisan).
 * Prioritas dihitung otomatis berdasarkan seberapa dekat deadline-nya.
 */
public class TugasKuliah extends Tugas {

    // super(...) memanggil constructor milik class induk (Tugas)
    public TugasKuliah(String judul, String deskripsi, LocalDate deadline) {
        super(judul, deskripsi, deadline);
    }

    /**
     * @Override menandakan method ini "menimpa" method abstract
     * dari class induk dengan implementasi khusus milik TugasKuliah.
     */
    @Override
    public String getPrioritas() {
        // toEpochDay() mengubah tanggal jadi angka, biar bisa dikurangi
        long selisih = getDeadline().toEpochDay() - LocalDate.now().toEpochDay();

        if (selisih <= 2) return "TINGGI";
        else if (selisih <= 7) return "SEDANG";
        else return "RENDAH";
    }
}
