package view;

import controller.MagazaYonetimSistemi;
import javax.swing.*;
import java.awt.*;

/**
 * Rapor penceresi - Sistem raporlarını gösterir
 */
public class RaporPenceresi extends JFrame {
    private MagazaYonetimSistemi sistem;

    public RaporPenceresi(MagazaYonetimSistemi sistem) {
        this.sistem = sistem;

        setTitle("Raporlar");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ana panel
        JPanel anaPanel = new JPanel(new BorderLayout(10, 10));
        anaPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        anaPanel.setBackground(new Color(240, 240, 240));

        // Üst panel (Butonlar)
        JPanel ustPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        ustPanel.setBackground(new Color(240, 240, 240));

        JButton butonGenelRapor = new JButton("Genel Rapor");
        butonGenelRapor.setFont(new Font("Arial", Font.PLAIN, 12));
        butonGenelRapor.setBackground(new Color(25, 75, 150));
        butonGenelRapor.setForeground(Color.WHITE);
        butonGenelRapor.setFocusPainted(false);
        butonGenelRapor.setPreferredSize(new Dimension(150, 40));

        JButton butonSubeRapor = new JButton("Şube Raporu");
        butonSubeRapor.setFont(new Font("Arial", Font.PLAIN, 12));
        butonSubeRapor.setBackground(new Color(25, 75, 150));
        butonSubeRapor.setForeground(Color.WHITE);
        butonSubeRapor.setFocusPainted(false);
        butonSubeRapor.setPreferredSize(new Dimension(150, 40));

        JButton butonTemizle = new JButton("Temizle");
        butonTemizle.setFont(new Font("Arial", Font.PLAIN, 12));
        butonTemizle.setBackground(new Color(150, 150, 150));
        butonTemizle.setForeground(Color.WHITE);
        butonTemizle.setFocusPainted(false);
        butonTemizle.setPreferredSize(new Dimension(150, 40));

        ustPanel.add(butonGenelRapor);
        ustPanel.add(butonSubeRapor);
        ustPanel.add(butonTemizle);

        // Orta panel (Metin alanı)
        JTextArea textAlani = new JTextArea();
        textAlani.setFont(new Font("Courier New", Font.PLAIN, 11));
        textAlani.setEditable(false);
        textAlani.setBackground(new Color(255, 255, 255));
        textAlani.setLineWrap(true);
        textAlani.setWrapStyleWord(true);

        JScrollPane kaydırmaAlani = new JScrollPane(textAlani);
        kaydırmaAlani.setBorder(BorderFactory.createTitledBorder("Rapor İçeriği"));

        // Buton işlemleri
        butonGenelRapor.addActionListener(e -> {
            String rapor = sistem.genelRaporuOlustur();
            textAlani.setText(rapor);
        });

        butonSubeRapor.addActionListener(e -> {
            String subeIdStr = JOptionPane.showInputDialog(this, "Şube ID giriniz:");
            if (subeIdStr != null && !subeIdStr.isEmpty()) {
                try {
                    int subeId = Integer.parseInt(subeIdStr);
                    String rapor = sistem.subeRaporuOlustur(subeId);
                    textAlani.setText(rapor);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Geçerli bir ID giriniz!", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        butonTemizle.addActionListener(e -> textAlani.setText(""));

        anaPanel.add(ustPanel, BorderLayout.NORTH);
        anaPanel.add(kaydırmaAlani, BorderLayout.CENTER);

        add(anaPanel);
    }
}
