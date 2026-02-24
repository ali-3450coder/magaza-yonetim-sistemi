package view;

import controller.MagazaYonetimSistemi;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Satış yönetimi penceresi - Satış işlemlerini gerçekleştirir
 */
public class SatisYonetimi extends JFrame {
    private MagazaYonetimSistemi sistem;
    private JTable tabloSatislar;
    private DefaultTableModel modelTablosu;

    public SatisYonetimi(MagazaYonetimSistemi sistem) {
        this.sistem = sistem;

        setTitle("Satış Yönetimi");
        setSize(1100, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ana panel
        JPanel anaPanel = new JPanel(new BorderLayout(10, 10));
        anaPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        anaPanel.setBackground(new Color(240, 240, 240));

        // Üst panel (Satış yapma formu)
        JPanel ustPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        ustPanel.setBorder(BorderFactory.createTitledBorder("Yeni Satış Yap"));
        ustPanel.setBackground(new Color(250, 250, 250));

        JLabel labelSube = new JLabel("Şube Seç:");
        labelSube.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPSubeler = new JComboBox<>();
        comboPSubeler.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelUrun = new JLabel("Ürün Seç:");
        labelUrun.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPUrunler = new JComboBox<>();
        comboPUrunler.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelMiktar = new JLabel("Satış Miktarı:");
        labelMiktar.setFont(new Font("Arial", Font.PLAIN, 12));
        JTextField textMiktar = new JTextField();
        textMiktar.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton butonSatisYap = new JButton("Satış Yap");
        butonSatisYap.setBackground(new Color(25, 150, 75));
        butonSatisYap.setForeground(Color.WHITE);
        butonSatisYap.setFocusPainted(false);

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
        ustPanel.add(butonSatisYap);
        ustPanel.add(butonYenile);

        // Orta panel (Tablo)
        JPanel ortaPanel = new JPanel(new BorderLayout());
        ortaPanel.setBorder(BorderFactory.createTitledBorder("Satış Geçmişi"));
        ortaPanel.setBackground(new Color(250, 250, 250));

        String[] sutunBasliklari = { "ID", "Şube ID", "Ürün ID", "Miktar", "Birim Fiyat (TL)", "Toplam (TL)", "Tarih" };
        modelTablosu = new DefaultTableModel(sutunBasliklari, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabloSatislar = new JTable(modelTablosu);
        tabloSatislar.setFont(new Font("Arial", Font.PLAIN, 11));
        tabloSatislar.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        tabloSatislar.setRowHeight(25);

        JScrollPane kaydırmaAlani = new JScrollPane(tabloSatislar);
        ortaPanel.add(kaydırmaAlani, BorderLayout.CENTER);

        // Buton işlemleri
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

        butonSatisYap.addActionListener(e -> {
            try {
                if (comboPSubeler.getSelectedIndex() < 0 || comboPUrunler.getSelectedIndex() < 0) {
                    JOptionPane.showMessageDialog(this, "Lütfen şube ve ürün seçiniz!", "Uyarı",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int subeId = Integer.parseInt(comboPSubeler.getSelectedItem().toString().split(" - ")[0]);
                int urunId = Integer.parseInt(comboPUrunler.getSelectedItem().toString().split(" - ")[0]);
                int miktar = Integer.parseInt(textMiktar.getText().trim());

                if (sistem.satisYap(subeId, urunId, miktar)) {
                    JOptionPane.showMessageDialog(this, "Satış başarıyla gerçekleştirildi!", "Başarı",
                            JOptionPane.INFORMATION_MESSAGE);
                    textMiktar.setText("");
                    listeYenile();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen geçerli miktar giriniz!", "Hata",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        anaPanel.add(ustPanel, BorderLayout.NORTH);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);

        add(anaPanel);
        butonYenile.doClick();
    }

    private void listeYenile() {
        modelTablosu.setRowCount(0);
        List<SatisIslem> satislar = sistem.tumsSatislariListele();
        for (SatisIslem satis : satislar) {
            modelTablosu.addRow(new Object[] {
                    satis.getSatisId(),
                    satis.getSubeId(),
                    satis.getUrunId(),
                    satis.getMiktar(),
                    String.format("%.2f", satis.getBirimFiyat()),
                    String.format("%.2f", satis.getToplamFiyat()),
                    satis.getTarih().toString()
            });
        }
    }
}
