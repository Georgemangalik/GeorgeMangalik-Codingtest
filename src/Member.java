package src;

public class Member {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String membership;
    private int regYear;
    private int duration;
    private int limit;
    private int discount;

    public Member(String id, String name, String email, String phone, String membership,
                  int regYear, int duration, int limit, int discount) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membership = membership;
        this.regYear = regYear;
        this.duration = duration;
        this.limit = limit;
        this.discount = discount;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getMembership() { return membership; }
    public int getDiscount() { return discount; }

    public void upgradeMembership(String newType, int newLimit, int newDiscount) {
        this.membership = newType;
        this.limit = newLimit;
        this.discount = newDiscount;
    }

    @Override
    public String toString() {
        return "[%s] %s\nEmail         : %s\nPhone         : %s\nMembership    : %s\nTahun Daftar  : %d\nDurasi Member : %d tahun\nBatas Pinjam  : %d buku\nDiskon Denda  : %d%%"
                .formatted(id, name, email, phone, membership, regYear, duration, limit, discount);
    }
}
