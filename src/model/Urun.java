package model;

/**
 * Ürün sınıfı - Zincir mağazada satılan ürünleri temsil eder.
 * Her ürünün kodu, adı, fiyatı ve kategorisi vardır.
 */
public class Urun {
    private int urunId;
    private String urunAdi;
    private double fiyat;
    private String kategori;

    /**
     * Ürün nesnesini oluşturur.
     * 
     * @param urunId   Ürünün benzersiz kimliği
     * @param urunAdi  Ürünün adı
     * @param fiyat    Ürünün birim fiyatı
     * @param kategori Ürünün kategorisi
     */
    public Urun(int urunId, String urunAdi, double fiyat, String kategori) {
        this.urunId = urunId;
        this.urunAdi = urunAdi;
        this.fiyat = fiyat;
        this.kategori = kategori;
    }

    // Getter ve Setter metodları
    public int getUrunId() {
        return urunId;
    }

    public void setUrunId(int urunId) {
        this.urunId = urunId;
    }

    public String getUrunAdi() {
        return urunAdi;
    }

    public void setUrunAdi(String urunAdi) {
        this.urunAdi = urunAdi;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        if (fiyat > 0) {
            this.fiyat = fiyat;
        } else {
            throw new IllegalArgumentException("Fiyat pozitif bir sayı olmalıdır!");
        }
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    /**
     * Ürünün bilgilerini gösterir.
     */
    public String bilgileriGoster() {
        return String.format("ID: %d | Ad: %s | Fiyat: %.2f TL | Kategori: %s",
                urunId, urunAdi, fiyat, kategori);
    }

    @Override
    public String toString() {
        return bilgileriGoster();
    }
}
