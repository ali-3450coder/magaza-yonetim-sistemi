package model;

/**
 * Şube sınıfı - Zincir mağazanın her bir şubesini temsil eder.
 * Her şubenin kendi kimliği, adı ve konumu vardır.
 */
public class Sube {
    private int subeId;
    private String subeAdi;
    private String subeKonumu;

    /**
     * Şube nesnesini oluşturur.
     * 
     * @param subeId     Şubenin benzersiz kimliği
     * @param subeAdi    Şubenin adı
     * @param subeKonumu Şubenin konumu/adresi
     */
    public Sube(int subeId, String subeAdi, String subeKonumu) {
        this.subeId = subeId;
        this.subeAdi = subeAdi;
        this.subeKonumu = subeKonumu;
    }

    // Getter ve Setter metodları
    public int getSubeId() {
        return subeId;
    }

    public void setSubeId(int subeId) {
        this.subeId = subeId;
    }

    public String getSubeAdi() {
        return subeAdi;
    }

    public void setSubeAdi(String subeAdi) {
        this.subeAdi = subeAdi;
    }

    public String getSubeKonumu() {
        return subeKonumu;
    }

    public void setSubeKonumu(String subeKonumu) {
        this.subeKonumu = subeKonumu;
    }

    /**
     * Şubenin bilgilerini gösterir.
     */
    public String bilgileriGoster() {
        return "ID: " + subeId + " | Ad: " + subeAdi + " | Konum: " + subeKonumu;
    }

    @Override
    public String toString() {
        return bilgileriGoster();
    }
}
