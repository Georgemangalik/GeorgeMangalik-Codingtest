package src;

public class Book {
    private String id;
    private String title;
    private String author;
    private String category;
    private int year;
    private int age;
    private int total;
    private int available;

    public Book(String id, String title, String author, String category,
                int year, int age, int total, int available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.age = age;
        this.total = total;
        this.available = available;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getAvailable() { return available; }

    public void borrow() { available--; }
    public void returnBook() { available++; }

    @Override
    public String toString() {
        String status = (available <= 4) ? "Terbatas ⚠️" : "Banyak Tersedia ✓";
        return "[%s] %s\nPenulis       : %s\nKategori      : %s\nTahun Terbit  : %d\nUmur Buku     : %d tahun\nTotal Copy    : %d eksemplar\nTersedia      : %d eksemplar | Status: %s"
                .formatted(id, title, author, category, year, age, total, available, status);
    }
}
