package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * SatisIslem sınıfı - Satış işlemlerini kaydeder.
 * Her satış işleminde ürün, şube, miktar ve fiyat bilgisi vardır.
 */
public class SatisIslem {
    private int satisId;
    private int subeId;
    private int urunId;
    private int miktar;
    private double birimFiyat;
    private double toplamFiyat;
    private LocalDateTime tarih;

    /**
     * Satış işlemi nesnesini oluşturur.
     * 
     * @param satisId    Satış işleminin benzersiz kimliği
     * @param subeId     Satışın yapıldığı şubenin kimliği
     * @param urunId     Satılan ürünün kimliği
     * @param miktar     Satılan ürünün miktarı
     * @param birimFiyat Ürünün birim fiyatı
     */
    public SatisIslem(int satisId, int subeId, int urunId, int miktar, double birimFiyat) {
        this.satisId = satisId;
        this.subeId = subeId;
        this.urunId = urunId;
        this.miktar = miktar;
        this.birimFiyat = birimFiyat;
        this.toplamFiyat = miktar * birimFiyat;
        this.tarih = LocalDateTime.now();
    }

    // Getter metodları
    public int getSatisId() {
        return satisId;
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

    public double getBirimFiyat() {
        return birimFiyat;
    }

    public double getToplamFiyat() {
        return toplamFiyat;
    }

    public LocalDateTime getTarih() {
        return tarih;
    }

    /**
     * Satış işleminin bilgilerini gösterir.
     */
    public String bilgileriGoster() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
                "Satış ID: %d | Şube ID: %d | Ürün ID: %d | Miktar: %d | Birim Fiyat: %.2f TL | Toplam: %.2f TL | Tarih: %s",
                satisId, subeId, urunId, miktar, birimFiyat, toplamFiyat, tarih.format(formatter));
    }

    @Override
    public String toString() {
        return bilgileriGoster();
    }
}
