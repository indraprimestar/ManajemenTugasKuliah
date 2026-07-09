import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Main — titik masuk (entry point) program.
 * Menampilkan menu dan menangani semua input dari user lewat terminal.
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ManajemenTugas manajemen = new ManajemenTugas();

    public static void main(String[] args) {
        boolean berjalan = true; // penanda apakah program masih harus jalan

        System.out.println("=== APLIKASI MANAJEMEN TUGAS KULIAH ===");

        // while loop: ulangi terus menu sampai user pilih "Keluar"
        while (berjalan) {
            tampilkanMenu();
            int pilihan = bacaPilihan();

            switch (pilihan) {
                case 1:
                    manajemen.tampilkanSemua();
                    break;
                case 2:
                    manajemen.tampilkanBelumSelesai();
                    break;
                case 3:
                    tambahTugasBaru();
                    break;
                case 4:
                    hapusTugasUser();
                    break;
                case 5:
                    selesaikanTugasUser();
                    break;
                case 6:
                    berjalan = false; // ini akan menghentikan while loop
                    System.out.println(">> Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println(">> Pilihan tidak valid, coba lagi.");
            }
            System.out.println(); // baris kosong biar rapi
        }
        scanner.close(); // tutup resource Scanner saat program selesai
    }

    // Menampilkan daftar menu ke layar
    private static void tampilkanMenu() {
        System.out.println("------ MENU ------");
        System.out.println("1. Lihat semua tugas");
        System.out.println("2. Lihat tugas belum selesai");
        System.out.println("3. Tambah tugas baru");
        System.out.println("4. Hapus tugas");
        System.out.println("5. Tandai tugas selesai");
        System.out.println("6. Keluar");
        System.out.print("Pilih menu (1-6): ");
    }

    /**
     * Membaca pilihan menu dari keyboard dengan validasi,
     * supaya program tidak crash kalau user salah ketik (bukan angka).
     */
    private static int bacaPilihan() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // nilai ini akan jatuh ke "default" di switch
        }
    }

    // Menangani proses input tugas baru dari user
    private static void tambahTugasBaru() {
        System.out.print("Judul tugas: ");
        String judul = scanner.nextLine();

        System.out.print("Deskripsi: ");
        String deskripsi = scanner.nextLine();

        LocalDate deadline = bacaTanggal();
        if (deadline == null) return; // batal kalau format tanggal salah

        Tugas tugasBaru = new TugasKuliah(judul, deskripsi, deadline);
        manajemen.tambahTugas(tugasBaru);
    }

    /**
     * Membaca & memvalidasi input tanggal format YYYY-MM-DD.
     * Return null kalau formatnya salah.
     */
    private static LocalDate bacaTanggal() {
        System.out.print("Deadline (format YYYY-MM-DD, contoh 2026-07-15): ");
        String input = scanner.nextLine();
        try {
            return LocalDate.parse(input); // konversi teks jadi objek tanggal
        } catch (DateTimeParseException e) {
            System.out.println(">> Format tanggal salah. Tugas dibatalkan.");
            return null;
        }
    }

    // Menangani proses hapus tugas
    private static void hapusTugasUser() {
        manajemen.tampilkanSemua();
        System.out.print("Masukkan nomor tugas yang ingin dihapus: ");
        int nomor = bacaPilihan();
        manajemen.hapusTugas(nomor);
    }

    // Menangani proses menandai tugas selesai
    private static void selesaikanTugasUser() {
        manajemen.tampilkanSemua();
        System.out.print("Masukkan nomor tugas yang sudah selesai: ");
        int nomor = bacaPilihan();
        manajemen.tandaiSelesai(nomor);
    }
}
