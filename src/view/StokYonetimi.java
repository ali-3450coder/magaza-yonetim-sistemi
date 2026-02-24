package view;

import controller.MagazaYonetimSistemi;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Stok yönetimi penceresi - Şubelerin ürün stoğunu yönetir
 */
public class StokYonetimi extends JFrame {
    private MagazaYonetimSistemi sistem;
    private JTable tabloStoklar;
    private DefaultTableModel modelTablosu;

    public StokYonetimi(MagazaYonetimSistemi sistem) {
        this.sistem = sistem;

        setTitle("Stok Yönetimi");
        setSize(1000, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ana panel
        JPanel anaPanel = new JPanel(new BorderLayout(10, 10));
        anaPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        anaPanel.setBackground(new Color(240, 240, 240));

        // Üst panel (Stok ekleme formu)
        JPanel ustPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        ustPanel.setBorder(BorderFactory.createTitledBorder("Stok Ekle"));
        ustPanel.setBackground(new Color(250, 250, 250));

        JLabel labelSube = new JLabel("Şube Seç:");
        labelSube.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPSubeler = new JComboBox<>();
        comboPSubeler.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelUrun = new JLabel("Ürün Seç:");
        labelUrun.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPUrunler = new JComboBox<>();
        comboPUrunler.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelMiktar = new JLabel("Miktar:");
        labelMiktar.setFont(new Font("Arial", Font.PLAIN, 12));
        JTextField textMiktar = new JTextField();
        textMiktar.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton butonEkle = new JButton("Stok Ekle");
        butonEkle.setBackground(new Color(25, 150, 75));
        butonEkle.setForeground(Color.WHITE);
        butonEkle.setFocusPainted(false);

        JButton butonYenile = new JButton("Yenile");
        butonYenile.setBackground(new Color(50, 100, 150));
        butonYenile.setForeground(Color.WHITE);
        butonYenile.setFocusPainted(false);

        ustPanel.add(labelSube);
        ustPanel.add(comboPSubeler);
        ustPanel.add(labelUrun);
        ustPanel.add(comboPUrunler);
        ustPanel.add(labelMiktar);
        ustPanel.add(textMiktar);
        ustPanel.add(butonEkle);
        ustPanel.add(butonYenile);

        // Orta panel (Tablo)
        JPanel ortaPanel = new JPanel(new BorderLayout());
        ortaPanel.setBorder(BorderFactory.createTitledBorder("Stoklar Listesi"));
        ortaPanel.setBackground(new Color(250, 250, 250));

        String[] sutunBasliklari = { "Stok ID", "Şube ID", "Ürün ID", "Miktar" };
        modelTablosu = new DefaultTableModel(sutunBasliklari, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabloStoklar = new JTable(modelTablosu);
        tabloStoklar.setFont(new Font("Arial", Font.PLAIN, 12));
        tabloStoklar.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabloStoklar.setRowHeight(25);

        JScrollPane kaydırmaAlani = new JScrollPane(tabloStoklar);
        ortaPanel.add(kaydırmaAlani, BorderLayout.CENTER);

        // Alt panel (Güncelle butonu)
        JPanel altPanel = new JPanel();
        altPanel.setBackground(new Color(240, 240, 240));

        JButton butonGuncelle = new JButton("Seçili Stoğu Güncelle");
        butonGuncelle.setBackground(new Color(100, 150, 200));
        butonGuncelle.setForeground(Color.WHITE);
        butonGuncelle.setFocusPainted(false);

        altPanel.add(butonGuncelle);

        // ComboBox ve buton işlemleri
        butonYenile.addActionListener(e -> {
            comboPSubeler.removeAllItems();
            comboPUrunler.removeAllItems();
            for (Sube s : sistem.tumsSubeleriListele()) {
                comboPSubeler.addItem(s.getSubeId() + " - " + s.getSubeAdi());
            }
            for (Urun u : sistem.tumsUrunleriListele()) {
                comboPUrunler.addItem(u.getUrunId() + " - " + u.getUrunAdi());
            }
            listeYenile();
        });

        butonEkle.addActionListener(e -> {
            try {
                if (comboPSubeler.getSelectedIndex() < 0 || comboPUrunler.getSelectedIndex() < 0) {
                    JOptionPane.showMessageDialog(this, "Lütfen şube ve ürün seçiniz!", "Uyarı",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int subeId = Integer.parseInt(comboPSubeler.getSelectedItem().toString().split(" - ")[0]);
                int urunId = Integer.parseInt(comboPUrunler.getSelectedItem().toString().split(" - ")[0]);
                int miktar = Integer.parseInt(textMiktar.getText().trim());

                if (sistem.stokEkle(subeId, urunId, miktar)) {
                    JOptionPane.showMessageDialog(this, "Stok başarıyla eklendi!", "Başarı",
                            JOptionPane.INFORMATION_MESSAGE);
                    textMiktar.setText("");
                    listeYenile();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen geçerli miktar giriniz!", "Hata",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        butonGuncelle.addActionListener(e -> {
            int satir = tabloStoklar.getSelectedRow();
            if (satir < 0) {
                JOptionPane.showMessageDialog(this, "Lütfen bir stok seçiniz!", "Uyarı", JOptionPane.WARNING_MESSAGE);
            } else {
                String yeniMiktarStr = JOptionPane.showInputDialog(this, "Yeni miktar giriniz:");
                if (yeniMiktarStr != null && !yeniMiktarStr.isEmpty()) {
                    try {
                        int subeId = (Integer) modelTablosu.getValueAt(satir, 1);
                        int urunId = (Integer) modelTablosu.getValueAt(satir, 2);
                        int yeniMiktar = Integer.parseInt(yeniMiktarStr);

                        sistem.stokGuncelle(subeId, urunId, yeniMiktar);
                        JOptionPane.showMessageDialog(this, "Stok başarıyla güncellendi!", "Başarı",
                                JOptionPane.INFORMATION_MESSAGE);
                        listeYenile();
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Geçerli bir miktar giriniz!", "Hata",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        anaPanel.add(ustPanel, BorderLayout.NORTH);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);
        anaPanel.add(altPanel, BorderLayout.SOUTH);

        add(anaPanel);
        butonYenile.doClick();
    }

    private void listeYenile() {
        modelTablosu.setRowCount(0);
        List<Stok> stoklar = sistem.tumsStoklariListele();
        for (Stok stok : stoklar) {
            modelTablosu.addRow(new Object[] {
                    stok.getStokId(),
                    stok.getSubeId(),
                    stok.getUrunId(),
                    stok.getMiktar()
            });
        }
    }
}
