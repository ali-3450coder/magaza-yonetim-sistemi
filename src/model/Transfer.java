package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transfer sınıfı - Şubeler arası ürün transferini yönetir.
 * Bir şubeden diğer şubeye ürün transfer etmek için kullanılır.
 */
public class Transfer {
    private int transferId;
    private int kaynakSubeId;
    private int hedefSubeId;
    private int urunId;
    private int miktar;
    private LocalDateTime tarih;
    private String durum; // Beklemede, Onaylandı, İptal Edildi

    /**
     * Transfer nesnesini oluşturur.
     * 
     * @param transferId   Transfer işleminin benzersiz kimliği
     * @param kaynakSubeId Ürünün geleceği şubenin kimliği
     * @param hedefSubeId  Ürünün gideceği şubenin kimliği
     * @param urunId       Transferi yapılacak ürünün kimliği
     * @param miktar       Transferi yapılacak ürünün miktarı
     */
    public Transfer(int transferId, int kaynakSubeId, int hedefSubeId, int urunId, int miktar) {
        this.transferId = transferId;
        this.kaynakSubeId = kaynakSubeId;
        this.hedefSubeId = hedefSubeId;
        this.urunId = urunId;
        this.miktar = miktar;
        this.tarih = LocalDateTime.now();
        this.durum = "Beklemede";
    }

    // Getter metodları
    public int getTransferId() {
        return transferId;
    }

    public int getKaynakSubeId() {
        return kaynakSubeId;
    }

    public int getHedefSubeId() {
        return hedefSubeId;
    }

    public int getUrunId() {
        return urunId;
    }

    public int getMiktar() {
        return miktar;
    }

    public LocalDateTime getTarih() {
        return tarih;
    }

    public String getDurum() {
        return durum;
    }

    public void setDurum(String durum) {
        if (durum.equals("Beklemede") || durum.equals("Onaylandı") || durum.equals("İptal Edildi")) {
            this.durum = durum;
        } else {
            throw new IllegalArgumentException("Geçersiz durum!");
        }
    }

    /**
     * Transfer işlemini onaylar.
     */
    public void onayla() {
        this.durum = "Onaylandı";
    }

    /**
     * Transfer işlemini iptal eder.
     */
    public void iptal() {
        this.durum = "İptal Edildi";
    }

    /**
     * Transfer işleminin bilgilerini gösterir.
     */
    public String bilgileriGoster() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
                "Transfer ID: %d | Kaynak Şube: %d | Hedef Şube: %d | Ürün ID: %d | Miktar: %d | Durum: %s | Tarih: %s",
                transferId, kaynakSubeId, hedefSubeId, urunId, miktar, durum, tarih.format(formatter));
    }

    @Override
    public String toString() {
        return bilgileriGoster();
    }
}
