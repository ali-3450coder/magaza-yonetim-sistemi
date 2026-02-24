package view;

import controller.MagazaYonetimSistemi;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Ana pencere sınıfı - Uygulamanın başlangıç arayüzü
 */
public class AnaPencere extends JFrame {
    private MagazaYonetimSistemi sistem;

    public AnaPencere() {
        this.sistem = new MagazaYonetimSistemi();

        // Pencere ayarları
        setTitle("Zincir Mağaza Yönetim Sistemi");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Ana panel
        JPanel anaPanel = new JPanel();
        anaPanel.setLayout(new BorderLayout(10, 10));
        anaPanel.setBackground(new Color(240, 240, 240));
        anaPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Başlık
        JLabel baslikLabel = new JLabel("Zincir Mağaza Yönetim Sistemi", JLabel.CENTER);
        baslikLabel.setFont(new Font("Arial", Font.BOLD, 24));
        baslikLabel.setForeground(new Color(25, 75, 150));
        anaPanel.add(baslikLabel, BorderLayout.NORTH);

        // Buton paneli
        JPanel butonPaneli = new JPanel();
        butonPaneli.setLayout(new GridLayout(3, 2, 15, 15));
        butonPaneli.setBackground(new Color(240, 240, 240));

        // Butonlar
        String[] butonlariIsimler = {
                "Şube İşlemleri",
                "Ürün İşlemleri",
                "Stok İşlemleri",
                "Satış İşlemleri",
                "Transfer İşlemleri",
                "Raporlar"
        };

        for (String isim : butonlariIsimler) {
            JButton buton = new JButton(isim);
            buton.setFont(new Font("Arial", Font.PLAIN, 14));
            buton.setBackground(new Color(25, 75, 150));
            buton.setForeground(Color.WHITE);
            buton.setFocusPainted(false);
            buton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Buton işlemleri
            buton.addActionListener(e -> {
                switch (isim) {
                    case "Şube İşlemleri":
                        new SubeYonetimi(sistem).setVisible(true);
                        break;
                    case "Ürün İşlemleri":
                        new UrunYonetimi(sistem).setVisible(true);
                        break;
                    case "Stok İşlemleri":
                        new StokYonetimi(sistem).setVisible(true);
                        break;
                    case "Satış İşlemleri":
                        new SatisYonetimi(sistem).setVisible(true);
                        break;
                    case "Transfer İşlemleri":
                        new TransferYonetimi(sistem).setVisible(true);
                        break;
                    case "Raporlar":
                        new RaporPenceresi(sistem).setVisible(true);
                        break;
                }
            });

            butonPaneli.add(buton);
        }

        anaPanel.add(butonPaneli, BorderLayout.CENTER);

        // Alt bilgi
        JLabel altBilgiLabel = new JLabel("Hoş geldiniz! Lütfen işlem seçiniz...", JLabel.CENTER);
        altBilgiLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        altBilgiLabel.setForeground(new Color(100, 100, 100));
        anaPanel.add(altBilgiLabel, BorderLayout.SOUTH);

        add(anaPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AnaPencere());
    }
}
