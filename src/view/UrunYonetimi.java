package view;

import controller.MagazaYonetimSistemi;
import model.Urun;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Ürün yönetimi penceresi - Ürün ekleme ve listeleme işlemleri
 */
public class UrunYonetimi extends JFrame {
    private MagazaYonetimSistemi sistem;
    private JTable tabloUrunler;
    private DefaultTableModel modelTablosu;

    public UrunYonetimi(MagazaYonetimSistemi sistem) {
        this.sistem = sistem;

        setTitle("Ürün Yönetimi");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ana panel
        JPanel anaPanel = new JPanel(new BorderLayout(10, 10));
        anaPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        anaPanel.setBackground(new Color(240, 240, 240));

        // Üst panel (Ürün ekleme formu)
        JPanel ustPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        ustPanel.setBorder(BorderFactory.createTitledBorder("Yeni Ürün Ekle"));
        ustPanel.setBackground(new Color(250, 250, 250));

        JLabel labelAdi = new JLabel("Ürün Adı:");
        labelAdi.setFont(new Font("Arial", Font.PLAIN, 12));
        JTextField textAdi = new JTextField();
        textAdi.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelFiyat = new JLabel("Birim Fiyatı (TL):");
        labelFiyat.setFont(new Font("Arial", Font.PLAIN, 12));
        JTextField textFiyat = new JTextField();
        textFiyat.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelKategori = new JLabel("Kategori:");
        labelKategori.setFont(new Font("Arial", Font.PLAIN, 12));
        JTextField textKategori = new JTextField();
        textKategori.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton butonEkle = new JButton("Ürün Ekle");
        butonEkle.setBackground(new Color(25, 150, 75));
        butonEkle.setForeground(Color.WHITE);
        butonEkle.setFocusPainted(false);

        JButton butonYenile = new JButton("Listeyi Yenile");
        butonYenile.setBackground(new Color(50, 100, 150));
        butonYenile.setForeground(Color.WHITE);
        butonYenile.setFocusPainted(false);

        ustPanel.add(labelAdi);
        ustPanel.add(textAdi);
        ustPanel.add(labelFiyat);
        ustPanel.add(textFiyat);
        ustPanel.add(labelKategori);
        ustPanel.add(textKategori);
        ustPanel.add(butonEkle);
        ustPanel.add(butonYenile);

        // Orta panel (Tablo)
        JPanel ortaPanel = new JPanel(new BorderLayout());
        ortaPanel.setBorder(BorderFactory.createTitledBorder("Ürünler Listesi"));
        ortaPanel.setBackground(new Color(250, 250, 250));

        String[] sutunBasliklari = { "ID", "Adı", "Fiyat (TL)", "Kategori" };
        modelTablosu = new DefaultTableModel(sutunBasliklari, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabloUrunler = new JTable(modelTablosu);
        tabloUrunler.setFont(new Font("Arial", Font.PLAIN, 12));
        tabloUrunler.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabloUrunler.setRowHeight(25);

        JScrollPane kaydırmaAlani = new JScrollPane(tabloUrunler);
        ortaPanel.add(kaydırmaAlani, BorderLayout.CENTER);

        // Alt panel (Sil butonu)
        JPanel altPanel = new JPanel();
        altPanel.setBackground(new Color(240, 240, 240));

        JButton butonSil = new JButton("Seçili Ürünü Sil");
        butonSil.setBackground(new Color(200, 50, 50));
        butonSil.setForeground(Color.WHITE);
        butonSil.setFocusPainted(false);

        altPanel.add(butonSil);

        // Buton işlemleri
        butonEkle.addActionListener(e -> {
            String ad = textAdi.getText().trim();
            String fiyatStr = textFiyat.getText().trim();
            String kategori = textKategori.getText().trim();

            if (ad.isEmpty() || fiyatStr.isEmpty() || kategori.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurunuz!", "Uyarı",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                try {
                    double fiyat = Double.parseDouble(fiyatStr);
                    if (sistem.urunEkle(ad, fiyat, kategori)) {
                        JOptionPane.showMessageDialog(this, "Ürün başarıyla eklendi!", "Başarı",
                                JOptionPane.INFORMATION_MESSAGE);
                        textAdi.setText("");
                        textFiyat.setText("");
                        textKategori.setText("");
                        listeYenile();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Fiyat geçerli bir sayı olmalıdır!", "Hata",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        butonYenile.addActionListener(e -> listeYenile());

        butonSil.addActionListener(e -> {
            int satir = tabloUrunler.getSelectedRow();
            if (satir < 0) {
                JOptionPane.showMessageDialog(this, "Lütfen bir ürün seçiniz!", "Uyarı", JOptionPane.WARNING_MESSAGE);
            } else {
                int urunId = (Integer) modelTablosu.getValueAt(satir, 0);
                if (sistem.urunSil(urunId)) {
                    JOptionPane.showMessageDialog(this, "Ürün başarıyla silindi!", "Başarı",
                            JOptionPane.INFORMATION_MESSAGE);
                    listeYenile();
                }
            }
        });

        anaPanel.add(ustPanel, BorderLayout.NORTH);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);
        anaPanel.add(altPanel, BorderLayout.SOUTH);

        add(anaPanel);
        listeYenile();
    }

    private void listeYenile() {
        modelTablosu.setRowCount(0);
        List<Urun> urunler = sistem.tumsUrunleriListele();
        for (Urun urun : urunler) {
            modelTablosu.addRow(new Object[] {
                    urun.getUrunId(),
                    urun.getUrunAdi(),
                    String.format("%.2f", urun.getFiyat()),
                    urun.getKategori()
            });
        }
    }
}
