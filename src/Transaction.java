package src;

public class Transaction {
    private String id;
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private int lateDays;
    private int penalty;
    private String status;

    public Transaction(String id, Member member, Book book,
                       String borrowDate, String dueDate, String status) {
        this.id = id;
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    public void complete(String returnDate, int lateDays, int totalPenalty) {
        this.returnDate = returnDate;
        this.lateDays = lateDays;
        this.penalty = totalPenalty - (totalPenalty * member.getDiscount() / 100);
        this.status = (lateDays > 0) ? "SELESAI - TERLAMBAT ⚠️" : "SELESAI - TEPAT WAKTU ✓";
    }

    @Override
    public String toString() {
        if (status.contains("AKTIF")) {
            return "[%s] %s\nPeminjam      : %s (%s)\nBuku          : %s\nTgl Pinjam    : %s\nTgl Tempo     : %s\nStatus        : Masih Dipinjam (14 hari lagi)"
                    .formatted(id, status, member.getName(), member.getMembership(),
                            book.getTitle(), borrowDate, dueDate);
        }
        return "[%s] %s\nPeminjam      : %s (%s)\nBuku          : %s\nTgl Pinjam    : %s\nTgl Tempo     : %s\nTgl Kembali   : %s\nTerlambat     : %d hari\nDenda         : Rp %d"
                .formatted(id, status, member.getName(), member.getMembership(),
                        book.getTitle(), borrowDate, dueDate, returnDate, lateDays, penalty);
    }
}
