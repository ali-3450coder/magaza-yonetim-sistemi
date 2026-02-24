package view;

import controller.MagazaYonetimSistemi;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Transfer yönetimi penceresi - Şubeler arası ürün transferini yönetir
 */
public class TransferYonetimi extends JFrame {
    private MagazaYonetimSistemi sistem;
    private JTable tabloTransferler;
    private DefaultTableModel modelTablosu;

    public TransferYonetimi(MagazaYonetimSistemi sistem) {
        this.sistem = sistem;

        setTitle("Transfer Yönetimi");
        setSize(1150, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ana panel
        JPanel anaPanel = new JPanel(new BorderLayout(10, 10));
        anaPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        anaPanel.setBackground(new Color(240, 240, 240));

        // Üst panel (Transfer oluşturma formu)
        JPanel ustPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        ustPanel.setBorder(BorderFactory.createTitledBorder("Yeni Transfer Başlat"));
        ustPanel.setBackground(new Color(250, 250, 250));

        JLabel labelKaynakSube = new JLabel("Kaynak Şube:");
        labelKaynakSube.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPKaynakSube = new JComboBox<>();
        comboPKaynakSube.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelHedefSube = new JLabel("Hedef Şube:");
        labelHedefSube.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPHedefSube = new JComboBox<>();
        comboPHedefSube.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelUrun = new JLabel("Ürün:");
        labelUrun.setFont(new Font("Arial", Font.PLAIN, 12));
        JComboBox<String> comboPUrun = new JComboBox<>();
        comboPUrun.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel labelMiktar = new JLabel("Miktar:");
        labelMiktar.setFont(new Font("Arial", Font.PLAIN, 12));
        JTextField textMiktar = new JTextField();
        textMiktar.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton butonTransferBaslat = new JButton("Transfer Başlat");
        butonTransferBaslat.setBackground(new Color(25, 150, 75));
        butonTransferBaslat.setForeground(Color.WHITE);
        butonTransferBaslat.setFocusPainted(false);

        JButton butonYenile = new JButton("Yenile");
        butonYenile.setBackground(new Color(50, 100, 150));
        butonYenile.setForeground(Color.WHITE);
        butonYenile.setFocusPainted(false);

        ustPanel.add(labelKaynakSube);
        ustPanel.add(comboPKaynakSube);
        ustPanel.add(labelHedefSube);
        ustPanel.add(comboPHedefSube);
        ustPanel.add(labelUrun);
        ustPanel.add(comboPUrun);
        ustPanel.add(labelMiktar);
        ustPanel.add(textMiktar);
        ustPanel.add(butonTransferBaslat);
        ustPanel.add(butonYenile);

        // Orta panel (Tablo)
        JPanel ortaPanel = new JPanel(new BorderLayout());
        ortaPanel.setBorder(BorderFactory.createTitledBorder("Transfer Listesi"));
        ortaPanel.setBackground(new Color(250, 250, 250));

        String[] sutunBasliklari = { "ID", "Kaynak", "Hedef", "Ürün ID", "Miktar", "Durum", "Tarih" };
        modelTablosu = new DefaultTableModel(sutunBasliklari, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabloTransferler = new JTable(modelTablosu);
        tabloTransferler.setFont(new Font("Arial", Font.PLAIN, 11));
        tabloTransferler.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        tabloTransferler.setRowHeight(25);

        JScrollPane kaydırmaAlani = new JScrollPane(tabloTransferler);
        ortaPanel.add(kaydırmaAlani, BorderLayout.CENTER);

        // Alt panel (Onayla butonu)
        JPanel altPanel = new JPanel();
        altPanel.setBackground(new Color(240, 240, 240));

        JButton butonOnayla = new JButton("Seçili Transferi Onayla");
        butonOnayla.setBackground(new Color(100, 150, 200));
        butonOnayla.setForeground(Color.WHITE);
        butonOnayla.setFocusPainted(false);

        altPanel.add(butonOnayla);

        // Buton işlemleri
        butonYenile.addActionListener(e -> {
            comboPKaynakSube.removeAllItems();
            comboPHedefSube.removeAllItems();
            comboPUrun.removeAllItems();

            for (Sube s : sistem.tumsSubeleriListele()) {
                String item = s.getSubeId() + " - " + s.getSubeAdi();
                comboPKaynakSube.addItem(item);
                comboPHedefSube.addItem(item);
            }
            for (Urun u : sistem.tumsUrunleriListele()) {
                comboPUrun.addItem(u.getUrunId() + " - " + u.getUrunAdi());
            }
            listeYenile();
        });

        butonTransferBaslat.addActionListener(e -> {
            try {
                if (comboPKaynakSube.getSelectedIndex() < 0 || comboPHedefSube.getSelectedIndex() < 0
                        || comboPUrun.getSelectedIndex() < 0) {
                    JOptionPane.showMessageDialog(this, "Lütfen tüm seçimleri yapınız!", "Uyarı",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int kaynakSubeId = Integer.parseInt(comboPKaynakSube.getSelectedItem().toString().split(" - ")[0]);
                int hedefSubeId = Integer.parseInt(comboPHedefSube.getSelectedItem().toString().split(" - ")[0]);
                int urunId = Integer.parseInt(comboPUrun.getSelectedItem().toString().split(" - ")[0]);
                int miktar = Integer.parseInt(textMiktar.getText().trim());

                if (sistem.transferBaslat(kaynakSubeId, hedefSubeId, urunId, miktar)) {
                    JOptionPane.showMessageDialog(this, "Transfer başarıyla başlatıldı!", "Başarı",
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

        butonOnayla.addActionListener(e -> {
            int satir = tabloTransferler.getSelectedRow();
            if (satir < 0) {
                JOptionPane.showMessageDialog(this, "Lütfen bir transfer seçiniz!", "Uyarı",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                int transferId = (Integer) modelTablosu.getValueAt(satir, 0);
                if (sistem.transferiOnayla(transferId)) {
                    JOptionPane.showMessageDialog(this, "Transfer başarıyla onaylandı!", "Başarı",
                            JOptionPane.INFORMATION_MESSAGE);
                    listeYenile();
                } else {
                    JOptionPane.showMessageDialog(this, "Transfer onaylanırken hata oluştu!", "Hata",
                            JOptionPane.ERROR_MESSAGE);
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
        List<Transfer> transferler = sistem.tumsTransferleriListele();
        for (Transfer transfer : transferler) {
            modelTablosu.addRow(new Object[] {
                    transfer.getTransferId(),
                    transfer.getKaynakSubeId(),
                    transfer.getHedefSubeId(),
                    transfer.getUrunId(),
                    transfer.getMiktar(),
                    transfer.getDurum(),
                    transfer.getTarih().toString()
            });
        }
    }
}
