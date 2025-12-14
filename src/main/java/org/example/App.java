package org.example; // HAPUS baris ini jika di file kamu tidak ada tulisan package

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App {
    public static void main(String[] args) {
        // --- 1. Siapkan Frame (Jendela Utama) ---
        JFrame frame = new JFrame("Password Validation");
        frame.setSize(400, 200); // Ukuran jendela
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout()); // Agar posisi komponen rapi berurutan

        // --- 2. Tambahkan Label (Tulisan Petunjuk) ---
        JLabel label = new JLabel("Enter PIN (6 digits only):");
        frame.add(label);

        // --- 3. Buat Password Field (Tempat ketik PIN) ---
        // Angka 10 adalah lebar kolomnya
        JPasswordField passwordField = new JPasswordField(10);
        frame.add(passwordField);

        // --- 4. Tambahkan Tombol Validasi ---
        JButton button = new JButton("Validate");
        frame.add(button);

        // --- 5. Logika Pengecekan (Action Listener) ---
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengambil isi password dan mengubahnya jadi String
                String password = new String(passwordField.getPassword());

                // Cek 1: Apakah panjangnya TIDAK sama dengan 6?
                if (password.length() != 6) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "PIN must be exactly 6 characters long!", // Pesan Error Panjang
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return; // Stop proses di sini
                }

                // Cek 2: Apakah isinya BUKAN angka? (pakai Regex \\d+)
                if (!password.matches("\\d+")) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "PIN must contain digits only (no letters or symbols)!", // Pesan Error Huruf
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return; // Stop proses di sini
                }

                // Jika lolos kedua cek di atas, berarti Sukses
                JOptionPane.showMessageDialog(
                        frame,
                        "Correct PIN!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // --- 6. Tampilkan Frame ke Layar ---
        frame.setVisible(true);
    }
}