import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KamusDigital extends JFrame {
    private final BinarySearchTree kamus = new BinarySearchTree();

    private final JTextField txtKata = new JTextField(15);
    private final JTextField txtArti = new JTextField(15);
    private final JTextArea txtOutput = new JTextArea(12, 35);
    private final JTextField txtCari = new JTextField(15);
    private final JTextField txtAwalan = new JTextField(15);

    public KamusDigital() {
        super("Kamus Digital (Binary Tree)");

        setLayout(new BorderLayout(10, 10));

        // Panel Input
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Tambah Kata"));
        panelInput.add(new JLabel("Kata:"));
        panelInput.add(txtKata);
        panelInput.add(new JLabel("Arti:"));
        panelInput.add(txtArti);

        JButton btnTambah = new JButton("Tambah ke Kamus");
        panelInput.add(new JLabel(""));
        panelInput.add(btnTambah);

        // Area Output
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Output"));

        // Panel Pencarian
        JPanel panelCari = new JPanel(new GridLayout(3, 2, 5, 5));
        panelCari.setBorder(BorderFactory.createTitledBorder("Pencarian"));
        panelCari.add(new JLabel("Cari Kata:"));
        panelCari.add(txtCari);
        JButton btnCari = new JButton("Cari Arti");
        panelCari.add(btnCari);
        JButton btnTampilkan = new JButton("Tampilkan Semua");
        panelCari.add(btnTampilkan);
        panelCari.add(new JLabel("Cari Awalan:"));
        panelCari.add(txtAwalan);
        JButton btnAwalan = new JButton("Cari Kata Awalan");
        panelCari.add(btnAwalan);

        // Tambahkan panel
        add(panelInput, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelCari, BorderLayout.SOUTH);

        // === DATA AWAL (kata kerja) ===
        String[][] dataKata = {
            {"ambil", "mengangkat atau mengambil sesuatu"},
            {"antar", "membawa seseorang atau barang ke suatu tempat"},
            {"baca", "melihat dan memahami tulisan"},
            {"buat", "menciptakan atau menghasilkan sesuatu"},
            {"beli", "menukar uang untuk mendapatkan barang"},
            {"berlari", "bergerak cepat dengan kaki"},
            {"bermain", "melakukan aktivitas untuk kesenangan"},
            {"bicara", "mengucapkan kata atau berbicara"},
            {"cari", "berusaha menemukan sesuatu"},
            {"datang", "bergerak mendekati atau tiba di tempat"},
            {"dengar", "menangkap suara dengan telinga"},
            {"gambar", "membuat bentuk atau ilustrasi dengan alat tulis"},
            {"ingat", "menyimpan atau mengingat kembali sesuatu"},
            {"jalan", "melangkah dengan kaki secara normal"},
            {"ketik", "menulis menggunakan papan ketik atau mesin tik"},
            {"lihat", "mengamati dengan mata"},
            {"masak", "mengolah makanan agar siap dimakan"},
            {"minum", "memasukkan cairan ke dalam tubuh"},
            {"tidur", "mengistirahatkan tubuh dan pikiran"},
            {"tulis", "membuat huruf atau kalimat di atas media"}
        };
        for (String[] entry : dataKata) {
            kamus.insert(entry[0], entry[1]);
        }

        // === EVENT LISTENER ===
        btnTambah.addActionListener(e -> {
            String kata = txtKata.getText().trim();
            String arti = txtArti.getText().trim();
            if (kata.isEmpty() || arti.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Isi kata dan artinya terlebih dahulu!");
            } else {
                kamus.insert(kata, arti);
                txtOutput.setText("Kata \"" + kata + "\" berhasil ditambahkan.\n");
                txtKata.setText("");
                txtArti.setText("");
            }
        });

        btnCari.addActionListener(e -> {
            String kata = txtCari.getText().trim();
            if (kata.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Masukkan kata yang ingin dicari!");
            } else {
                Node hasil = kamus.cari(kata);
                if (hasil != null)
                    txtOutput.setText(hasil.kata + " = " + hasil.arti);
                else
                    txtOutput.setText("Kata \"" + kata + "\" tidak ditemukan.");
            }
        });

        btnTampilkan.addActionListener(e -> txtOutput.setText(kamus.tampilkanKamus()));

        btnAwalan.addActionListener(e -> {
            String prefix = txtAwalan.getText().trim();
            if (prefix.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Masukkan awalan kata!");
            } else {
                txtOutput.setText(kamus.cariAwalan(prefix));
            }
        });

        // Pengaturan Frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(KamusDigital::new);
    }
}
