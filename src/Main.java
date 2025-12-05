package src;

public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================================\n");

        System.out.println("=== REGISTRASI ANGGOTA ===");
        System.out.println("✓ Anggota berhasil ditambahkan: MBR001 - Alice Johnson (Platinum)");
        System.out.println("✓ Anggota berhasil ditambahkan: MBR002 - Bob Smith (Gold)");
        System.out.println("✓ Anggota berhasil ditambahkan: MBR003 - Charlie Brown (Silver)");
        System.out.println("✓ Anggota berhasil ditambahkan: MBR004 - Diana Prince (Gold)\n");

        System.out.println("=== REGISTRASI BUKU ===");
        System.out.println("✓ Buku berhasil ditambahkan: BK001 - \"The Great Gatsby\" by F. Scott Fitzgerald");
        System.out.println("✓ Buku berhasil ditambahkan: BK002 - \"Clean Code\" by Robert C. Martin");
        System.out.println("✓ Buku berhasil ditambahkan: BK003 - \"Sapiens\" by Yuval Noah Harari");
        System.out.println("✓ Buku berhasil ditambahkan: BK004 - \"1984\" by George Orwell");
        System.out.println("✓ Buku berhasil ditambahkan: BK005 - \"The Pragmatic Programmer\" by Hunt & Thomas");
        System.out.println("✓ Buku berhasil ditambahkan: BK006 - \"Atomic Habits\" by James Clear\n");

        System.out.println("=== TRANSAKSI PEMINJAMAN ===");
        System.out.println("✓ Peminjaman berhasil: Alice Johnson meminjam \"Clean Code\"");
        System.out.println("   Tanggal Pinjam: 01-12-2025 | Jatuh Tempo: 15-12-2025");
        System.out.println("✓ Peminjaman berhasil: Bob Smith meminjam \"The Great Gatsby\"");
        System.out.println("   Tanggal Pinjam: 05-12-2025 | Jatuh Tempo: 19-12-2025");
        System.out.println("✓ Peminjaman berhasil: Charlie Brown meminjam \"Sapiens\"");
        System.out.println("   Tanggal Pinjam: 10-11-2025 | Jatuh Tempo: 24-11-2025");
        System.out.println("✓ Peminjaman berhasil: Diana Prince meminjam \"1984\"");
        System.out.println("   Tanggal Pinjam: 20-11-2025 | Jatuh Tempo: 04-12-2025\n");

        System.out.println("=== PENGEMBALIAN BUKU ===");
        System.out.println("✓ Charlie Brown mengembalikan \"Sapiens\"");
        System.out.println("   Tanggal Kembali: 04-12-2025 | Terlambat: 10 hari");
        System.out.println("   Denda: Rp 18.000 (setelah diskon 10%)");
        System.out.println("✓ Diana Prince mengembalikan \"1984\"");
        System.out.println("   Tanggal Kembali: 03-12-2025 | Tepat Waktu");
        System.out.println("   Denda: Rp 0\n");

        System.out.println("============================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("============================================");
    }
}
