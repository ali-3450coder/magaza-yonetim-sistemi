package controller;

import model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MagazaYonetimSistemi sınıfı - Tüm sistem işlemlerini yönetir.
 * Şube, ürün, stok, satış ve transfer işlemlerini kontrol eder.
 */
public class MagazaYonetimSistemi {

    // Listelerde veri tutacağız (Veritabanı kullanmıyoruz)
    private List<Sube> subeler;
    private List<Urun> urunler;
    private List<Stok> stoklar;
    private List<SatisIslem> satislar;
    private List<Transfer> transferler;

    // ID sayaçları
    private int sonSubeId = 0;
    private int sonUrunId = 0;
    private int sonStokId = 0;
    private int sonSatisId = 0;
    private int sonTransferId = 0;

    /**
     * Sistem nesnesini oluşturur ve tüm listeleri başlatır.
     */
    public MagazaYonetimSistemi() {
        this.subeler = new ArrayList<>();
        this.urunler = new ArrayList<>();
        this.stoklar = new ArrayList<>();
        this.satislar = new ArrayList<>();
        this.transferler = new ArrayList<>();
    }

    // ============ ŞUBE İŞLEMLERİ ============

    /**
     * Sisteme yeni şube ekler.
     */
    public boolean subeEkle(String subeAdi, String subeKonumu) {
        try {
            if (subeAdi == null || subeAdi.isEmpty() || subeKonumu == null || subeKonumu.isEmpty()) {
                throw new IllegalArgumentException("Şube adı ve konumu boş olamaz!");
            }

            sonSubeId++;
            Sube yeniSube = new Sube(sonSubeId, subeAdi, subeKonumu);
            subeler.add(yeniSube);
            return true;
        } catch (Exception e) {
            System.err.println("Hata: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tüm şubeleri döndürür.
     */
    public List<Sube> tumsSubeleriListele() {
        return new ArrayList<>(subeler);
    }

    /**
     * ID'ye göre şube bulur.
     */
    public Sube subeIDyeGoreBul(int subeId) {
        for (Sube sube : subeler) {
            if (sube.getSubeId() == subeId) {
                return sube;
            }
        }
        return null;
    }

    /**
     * Şube siler.
     */
    public boolean subeSil(int subeId) {
        return subeler.removeIf(sube -> sube.getSubeId() == subeId);
    }

    // ============ ÜRÜN İŞLEMLERİ ============

    /**
     * Sisteme yeni ürün ekler.
     */
    public boolean urunEkle(String urunAdi, double fiyat, String kategori) {
        try {
            if (urunAdi == null || urunAdi.isEmpty() || kategori == null || kategori.isEmpty()) {
                throw new IllegalArgumentException("Ürün adı ve kategorisi boş olamaz!");
            }
            if (fiyat <= 0) {
                throw new IllegalArgumentException("Fiyat pozitif olmalıdır!");
            }

            sonUrunId++;
            Urun yeniUrun = new Urun(sonUrunId, urunAdi, fiyat, kategori);
            urunler.add(yeniUrun);
            return true;
        } catch (Exception e) {
            System.err.println("Hata: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tüm ürünleri döndürür.
     */
    public List<Urun> tumsUrunleriListele() {
        return new ArrayList<>(urunler);
    }

    /**
     * ID'ye göre ürün bulur.
     */
    public Urun urunIDyeGoreBul(int urunId) {
        for (Urun urun : urunler) {
            if (urun.getUrunId() == urunId) {
                return urun;
            }
        }
        return null;
    }

    /**
     * Ürün siler.
     */
    public boolean urunSil(int urunId) {
        return urunler.removeIf(urun -> urun.getUrunId() == urunId);
    }

    // ============ STOK İŞLEMLERİ ============

    /**
     * Şubeye ürün stoku ekler.
     */
    public boolean stokEkle(int subeId, int urunId, int miktar) {
        try {
            // Şube ve ürün kontrol
            if (subeIDyeGoreBul(subeId) == null) {
                throw new IllegalArgumentException("Şube bulunamadı!");
            }
            if (urunIDyeGoreBul(urunId) == null) {
                throw new IllegalArgumentException("Ürün bulunamadı!");
            }
            if (miktar <= 0) {
                throw new IllegalArgumentException("Miktar pozitif olmalıdır!");
            }

            // Aynı şube ve ürün için zaten stok varsa güncelle
            for (Stok stok : stoklar) {
                if (stok.getSubeId() == subeId && stok.getUrunId() == urunId) {
                    stok.stokEkle(miktar);
                    return true;
                }
            }

            // Yeni stok oluştur
            sonStokId++;
            Stok yeniStok = new Stok(sonStokId, subeId, urunId, miktar);
            stoklar.add(yeniStok);
            return true;
        } catch (Exception e) {
            System.err.println("Hata: " + e.getMessage());
            return false;
        }
    }

    /**
     * Şubenin stok listesini döndürür.
     */
    public List<Stok> subeninStoklariniBul(int subeId) {
        List<Stok> subeStokları = new ArrayList<>();
        for (Stok stok : stoklar) {
            if (stok.getSubeId() == subeId) {
                subeStokları.add(stok);
            }
        }
        return subeStokları;
    }

    /**
     * Tüm stokları döndürür.
     */
    public List<Stok> tumsStoklariListele() {
        return new ArrayList<>(stoklar);
    }

    /**
     * Ürün miktarını kontrol eder.
     */
    public int subedeUrunMiktariKontrolEt(int subeId, int urunId) {
        for (Stok stok : stoklar) {
            if (stok.getSubeId() == subeId && stok.getUrunId() == urunId) {
                return stok.getMiktar();
            }
        }
        return 0;
    }

    // ============ SATIŞ İŞLEMLERİ ============

    /**
     * Müşteriye ürün satır.
     */
    public boolean satisYap(int subeId, int urunId, int miktar) {
        try {
            // Kontrol işlemleri
            if (subeIDyeGoreBul(subeId) == null) {
                throw new IllegalArgumentException("Şube bulunamadı!");
            }

            Urun urun = urunIDyeGoreBul(urunId);
            if (urun == null) {
                throw new IllegalArgumentException("Ürün bulunamadı!");
            }

            if (miktar <= 0) {
                throw new IllegalArgumentException("Miktar pozitif olmalıdır!");
            }

            // Stok kontrol
            int mevcutMiktar = subedeUrunMiktariKontrolEt(subeId, urunId);
            if (mevcutMiktar < miktar) {
                throw new IllegalArgumentException("Yeterli stok yok! Mevcut: " + mevcutMiktar);
            }

            // Satış işlemini kaydettir
            sonSatisId++;
            SatisIslem satis = new SatisIslem(sonSatisId, subeId, urunId, miktar, urun.getFiyat());
            satislar.add(satis);

            // Stok güncelle
            for (Stok stok : stoklar) {
                if (stok.getSubeId() == subeId && stok.getUrunId() == urunId) {
                    stok.stokCikar(miktar);
                    break;
                }
            }

            return true;
        } catch (Exception e) {
            System.err.println("Hata: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tüm satış işlemlerini döndürür.
     */
    public List<SatisIslem> tumsSatislariListele() {
        return new ArrayList<>(satislar);
    }

    /**
     * Şubedeki satışları döndürür.
     */
    public List<SatisIslem> subeninSatislariniAl(int subeId) {
        List<SatisIslem> subeSatislari = new ArrayList<>();
        for (SatisIslem satis : satislar) {
            if (satis.getSubeId() == subeId) {
                subeSatislari.add(satis);
            }
        }
        return subeSatislari;
    }

    // ============ TRANSFER İŞLEMLERİ ============

    /**
     * Şubeler arası ürün transferi başlatır.
     */
    public boolean transferBaslat(int kaynakSubeId, int hedefSubeId, int urunId, int miktar) {
        try {
            // Kontrol işlemleri
            if (subeIDyeGoreBul(kaynakSubeId) == null || subeIDyeGoreBul(hedefSubeId) == null) {
                throw new IllegalArgumentException("Şube bulunamadı!");
            }

            if (kaynakSubeId == hedefSubeId) {
                throw new IllegalArgumentException("Kaynak ve hedef şube aynı olamaz!");
            }

            if (urunIDyeGoreBul(urunId) == null) {
                throw new IllegalArgumentException("Ürün bulunamadı!");
            }

            if (miktar <= 0) {
                throw new IllegalArgumentException("Miktar pozitif olmalıdır!");
            }

            // Stok kontrol
            int mevcutMiktar = subedeUrunMiktariKontrolEt(kaynakSubeId, urunId);
            if (mevcutMiktar < miktar) {
                throw new IllegalArgumentException("Kaynak şubede yeterli stok yok!");
            }

            // Transfer oluştur
            sonTransferId++;
            Transfer yeniTransfer = new Transfer(sonTransferId, kaynakSubeId, hedefSubeId, urunId, miktar);
            transferler.add(yeniTransfer);

            return true;
        } catch (Exception e) {
            System.err.println("Hata: " + e.getMessage());
            return false;
        }
    }

    /**
     * Beklemede olan transfer işlemini onaylar ve stok güncellemesi yapar.
     */
    public boolean transferiOnayla(int transferId) {
        try {
            Transfer transfer = null;
            for (Transfer t : transferler) {
                if (t.getTransferId() == transferId) {
                    transfer = t;
                    break;
                }
            }

            if (transfer == null) {
                throw new IllegalArgumentException("Transfer bulunamadı!");
            }

            if (!transfer.getDurum().equals("Beklemede")) {
                throw new IllegalArgumentException("Sadece beklemede olan transferler onaylanabilir!");
            }

            // Stok güncelle
            // Kaynak şubeden çıkar
            for (Stok stok : stoklar) {
                if (stok.getSubeId() == transfer.getKaynakSubeId() &&
                        stok.getUrunId() == transfer.getUrunId()) {
                    stok.stokCikar(transfer.getMiktar());
                    break;
                }
            }

            // Hedef şubeye ekle
            stokEkle(transfer.getHedefSubeId(), transfer.getUrunId(), transfer.getMiktar());

            // Transfer durumunu güncelle
            transfer.onayla();

            return true;
        } catch (Exception e) {
            System.err.println("Hata: " + e.getMessage());
            return false;
        }
    }

    /**
     * Tüm transfer işlemlerini döndürür.
     */
    public List<Transfer> tumsTransferleriListele() {
        return new ArrayList<>(transferler);
    }

    // ============ RAPOR İŞLEMLERİ ============

    /**
     * Stok güncelle
     */
    public void stokGuncelle(int subeId, int urunId, int miktar) {
        for (Stok stok : stoklar) {
            if (stok.getSubeId() == subeId && stok.getUrunId() == urunId) {
                stok.setMiktar(miktar);
                return;
            }
        }
    }

    /**
     * Genel sistem raporunu oluşturur.
     */
    public String genelRaporuOlustur() {
        StringBuilder rapor = new StringBuilder();
        rapor.append("================== GENEL SISTEM RAPORU ==================\n");
        rapor.append("\n--- ŞUBELER ---\n");
        rapor.append("Toplam Şube: ").append(subeler.size()).append("\n");
        for (Sube sube : subeler) {
            rapor.append(sube.bilgileriGoster()).append("\n");
        }

        rapor.append("\n--- ÜRÜNLER ---\n");
        rapor.append("Toplam Ürün: ").append(urunler.size()).append("\n");
        for (Urun urun : urunler) {
            rapor.append(urun.bilgileriGoster()).append("\n");
        }

        rapor.append("\n--- STOKLAR ---\n");
        rapor.append("Toplam Stok Kaydı: ").append(stoklar.size()).append("\n");
        for (Stok stok : stoklar) {
            rapor.append(stok.bilgileriGoster()).append("\n");
        }

        rapor.append("\n--- SATIŞLAR ---\n");
        rapor.append("Toplam Satış: ").append(satislar.size()).append("\n");
        double toplamGelir = 0;
        for (SatisIslem satis : satislar) {
            rapor.append(satis.bilgileriGoster()).append("\n");
            toplamGelir += satis.getToplamFiyat();
        }
        rapor.append("Toplam Gelir: ").append(String.format("%.2f", toplamGelir)).append(" TL\n");

        rapor.append("\n--- TRANSFERLER ---\n");
        rapor.append("Toplam Transfer: ").append(transferler.size()).append("\n");
        for (Transfer transfer : transferler) {
            rapor.append(transfer.bilgileriGoster()).append("\n");
        }

        rapor.append("\n========================================================\n");
        return rapor.toString();
    }

    /**
     * Şube bazlı rapor oluşturur.
     */
    public String subeRaporuOlustur(int subeId) {
        Sube sube = subeIDyeGoreBul(subeId);
        if (sube == null) {
            return "Şube bulunamadı!";
        }

        StringBuilder rapor = new StringBuilder();
        rapor.append("================== ŞUBE RAPORU: ").append(sube.getSubeAdi()).append(" ==================\n");
        rapor.append(sube.bilgileriGoster()).append("\n");

        rapor.append("\n--- STOKLAR ---\n");
        List<Stok> subeStokları = subeninStoklariniBul(subeId);
        for (Stok stok : subeStokları) {
            Urun urun = urunIDyeGoreBul(stok.getUrunId());
            if (urun != null) {
                rapor.append(urun.getUrunAdi()).append(" - Miktar: ").append(stok.getMiktar()).append("\n");
            }
        }

        rapor.append("\n--- SATIŞLAR ---\n");
        List<SatisIslem> subeSatislari = subeninSatislariniAl(subeId);
        double toplamGelir = 0;
        for (SatisIslem satis : subeSatislari) {
            Urun urun = urunIDyeGoreBul(satis.getUrunId());
            if (urun != null) {
                rapor.append(urun.getUrunAdi()).append(" x").append(satis.getMiktar())
                        .append(" = ").append(String.format("%.2f", satis.getToplamFiyat())).append(" TL\n");
                toplamGelir += satis.getToplamFiyat();
            }
        }
        rapor.append("Toplam Gelir: ").append(String.format("%.2f", toplamGelir)).append(" TL\n");

        rapor.append("\n========================================================\n");
        return rapor.toString();
    }
}
