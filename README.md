# MagazaYonetim

Java Swing ile geliştirilmiş zincir mağaza yönetim uygulaması. Uygulama; şube, ürün, stok, satış, transfer ve raporlama süreçlerini tek bir masaüstü arayüzünde yönetmeyi hedefler.

## Proje Özeti
- Çok şubeli mağaza yapısını modelleyen bir yönetim sistemidir.
- Temel işlevler modüler ekranlara ayrılmıştır.
- Kullanıcı, ana ekrandan ilgili yönetim paneline geçerek işlemleri yapar.
- Model-Controller-View yaklaşımıyla katmanlı bir yapı izlenir.

## Özellikler
- Şube yönetimi
- Ürün yönetimi
- Stok yönetimi
- Satış işlemleri
- Şubeler arası transfer
- Rapor ekranları

## Mimari Yapı
- `model`: veri varlıkları ve iş kurallarını taşıyan sınıflar (`Urun`, `Stok`, `Sube`, `SatisIslem`, `Transfer`)
- `controller`: uygulama servisleri ve operasyon akışı (`MagazaYonetimSistemi`)
- `view`: Swing tabanlı kullanıcı arayüzü (`AnaPencere` ve diğer yönetim pencereleri)

## Gereksinimler
- Java JDK 17+

## Derleme
Proje klasöründe:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out src/model/*.java src/controller/*.java src/view/*.java
```

## Çalıştırma
```powershell
java -cp out view.AnaPencere
```

## Kullanım Akışı
1. Uygulamayı başlat.
2. Ana menüdeki modüllerden birini seç.
3. İlgili pencerede CRUD/işlem adımlarını uygula.
4. Rapor ekranından mevcut durumu kontrol et.

## Klasör Yapısı
- `src/model`: veri modelleri
- `src/controller`: iş mantığı ve sistem koordinasyonu
- `src/view`: Swing arayüz katmanı
- `out`: derleme çıktısı (git tarafından izlenmez)

## Notlar
- Proje eğitim ve uygulama geliştirme pratiği amacıyla hazırlanmıştır.
- Swing arayüzü sayesinde masaüstü ortamında doğrudan çalışır, ek framework bağımlılığı gerektirmez.
