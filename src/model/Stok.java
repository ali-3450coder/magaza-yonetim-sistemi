package model;

/**
 * Stok sınıfı - Her şubedeki ürün stoğunu yönetir.
 * Bir şubeye ait bir ürünün miktarını tutar.
 */
public class Stok {
    private int stokId;
    private int subeId;
    private int urunId;
    private int miktar;

    /**
     * Stok nesnesini oluşturur.
     * 
     * @param stokId Stok kaydının benzersiz kimliği
     * @param subeId Şubenin kimliği
     * @param urunId Ürünün kimliği
     * @param miktar Ürünün miktarı
     */
    public Stok(int stokId, int subeId, int urunId, int miktar) {
        this.stokId = stokId;
        this.subeId = subeId;
        this.urunId = urunId;
        this.miktar = miktar;
    }

    // Getter ve Setter metodları
    public int getStokId() {
        return stokId;
    }

    public int getSubeId() {
        return subeId;
    }

    public int getUrunId() {
        return urunId;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        if (miktar >= 0) {
            this.miktar = miktar;
        } else {
            throw new IllegalArgumentException("Miktar negatif olamaz!");
        }
    }

    /**
     * Stoğa ürün ekler.
     * 
     * @param miktar Eklenecek ürün miktarı
     */
    public void stokEkle(int miktar) {
        if (miktar > 0) {
            this.miktar += miktar;
        } else {
            throw new IllegalArgumentException("Eklenecek miktar pozitif olmalıdır!");
        }
    }

    /**
     * Stoğtan ürün çıkarır.
     * 
     * @param miktar Çıkarılacak ürün miktarı
     * @return Çıkarma işlemi başarılı ise true
     */
    public boolean stokCikar(int miktar) {
        if (miktar > 0 && this.miktar >= miktar) {
            this.miktar -= miktar;
            return true;
        }
        return false;
    }

    /**
     * Stoğun bilgilerini gösterir.
     */
    public String bilgileriGoster() {
        return String.format("Stok ID: %d | Şube ID: %d | Ürün ID: %d | Miktar: %d",
                stokId, subeId, urunId, miktar);
    }

    @Override
    public String toString() {
        return bilgileriGoster();
    }
}
