package aplikasipenghitunganhari;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import com.toedter.calendar.JCalendar;

public class PenghitunganHariFrame extends JFrame {

    private JLabel lblJudul, lblBulan, lblTahun, lblInfo, lblSelisih;
    private JComboBox<String> cmbBulan;
    private JSpinner spnTahun;
    private JButton btnHitung, btnSelisih;
    private JTextArea txtHasil;
    private JScrollPane scrollHasil;
    private JCalendar calTanggal1, calTanggal2;

    public PenghitunganHariFrame() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Aplikasi Penghitungan Hari");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 650);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        setResizable(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Judul
        lblJudul = new JLabel("Aplikasi Penghitungan Hari", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblJudul, gbc);

        // Label dan ComboBox Bulan
        lblBulan = new JLabel("Pilih Bulan:");
        gbc.gridy++;
        gbc.gridwidth = 1;
        add(lblBulan, gbc);

        cmbBulan = new JComboBox<>(new String[]{
                "Januari", "Februari", "Maret", "April", "Mei", "Juni",
                "Juli", "Agustus", "September", "Oktober", "November", "Desember"
        });
        gbc.gridx = 1;
        add(cmbBulan, gbc);

        // Label dan Spinner Tahun
        gbc.gridx = 0; gbc.gridy++;
        lblTahun = new JLabel("Masukkan Tahun:");
        add(lblTahun, gbc);

        spnTahun = new JSpinner(new SpinnerNumberModel(LocalDate.now().getYear(), 1, 9999, 1));
        gbc.gridx = 1;
        add(spnTahun, gbc);

        // Tombol Hitung
        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        btnHitung = new JButton("Hitung Jumlah Hari");
        add(btnHitung, gbc);

        // Area Hasil
        gbc.gridy++;
        txtHasil = new JTextArea(8, 30);
        txtHasil.setEditable(false);
        txtHasil.setBorder(BorderFactory.createTitledBorder("Hasil Perhitungan"));
        scrollHasil = new JScrollPane(txtHasil);
        add(scrollHasil, gbc);

        // Separator
        gbc.gridy++;
        lblInfo = new JLabel("Hitung Selisih Hari Antara Dua Tanggal:");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(lblInfo, gbc);

        // Kalender pertama
        gbc.gridy++;
        calTanggal1 = new JCalendar();
        calTanggal1.setBorder(BorderFactory.createTitledBorder("Tanggal Pertama"));
        add(calTanggal1, gbc);

        // Kalender kedua
        gbc.gridy++;
        calTanggal2 = new JCalendar();
        calTanggal2.setBorder(BorderFactory.createTitledBorder("Tanggal Kedua"));
        add(calTanggal2, gbc);

        // Tombol Hitung Selisih
        gbc.gridy++;
        btnSelisih = new JButton("Hitung Selisih Hari");
        add(btnSelisih, gbc);

        // Label hasil selisih
        gbc.gridy++;
        lblSelisih = new JLabel("Selisih Hari: -", SwingConstants.CENTER);
        lblSelisih.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(lblSelisih, gbc);

        // === EVENT LISTENERS ===

        // Tombol Hitung Hari
        btnHitung.addActionListener(e -> hitungJumlahHari());

        // Tombol Hitung Selisih
        btnSelisih.addActionListener(e -> hitungSelisihHari());

        // Validasi tahun
        spnTahun.addChangeListener(e -> {
            int tahun = (int) spnTahun.getValue();
            if (tahun < 1) {
                JOptionPane.showMessageDialog(this,
                        "Tahun tidak boleh kurang dari 1!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
                spnTahun.setValue(LocalDate.now().getYear());
            }
        });
    }

    private void hitungJumlahHari() {
        try {
            int bulan = cmbBulan.getSelectedIndex() + 1;
            int tahun = (int) spnTahun.getValue();

            YearMonth yearMonth = YearMonth.of(tahun, bulan);
            int jumlahHari = yearMonth.lengthOfMonth();

            LocalDate tanggalPertama = yearMonth.atDay(1);
            LocalDate tanggalTerakhir = yearMonth.atEndOfMonth();
            boolean kabisat = Year.isLeap(tahun);

            String hasil = String.format(
                    "Bulan: %s %d%nJumlah Hari: %d%n%s%nHari Pertama: %s%nHari Terakhir: %s",
                    cmbBulan.getSelectedItem(),
                    tahun,
                    jumlahHari,
                    kabisat ? "Tahun kabisat ✅" : "Bukan tahun kabisat ❌",
                    tanggalPertama.getDayOfWeek(),
                    tanggalTerakhir.getDayOfWeek()
            );

            txtHasil.setText(hasil);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menghitung hari.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hitungSelisihHari() {
        try {
            LocalDate tgl1 = calTanggal1.getDate().toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate tgl2 = calTanggal2.getDate().toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();

            long selisih = ChronoUnit.DAYS.between(tgl1, tgl2);

            lblSelisih.setText(String.format("Selisih Hari: %d hari", Math.abs(selisih)));

            txtHasil.setText(String.format(
                    "Tanggal 1: %s%nTanggal 2: %s%nSelisih Hari: %d hari",
                    tgl1.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                    tgl2.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                    Math.abs(selisih)
            ));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menghitung selisih hari.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PenghitunganHariFrame().setVisible(true));
    }
}
