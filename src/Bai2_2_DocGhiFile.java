import javax.swing.*;
import java.io.*;

public class Bai2_2_DocGhiFile extends JFrame {
    private JTextField txtFileName, txtNhapChuoi, txtNoiDungFile;
    private JButton btDocFileNhiPhan, btVietFileNhiPhan, btDocFileVanBan, btVietFileVanBan;

    public Bai2_2_DocGhiFile() {
        setTitle("Bài 2.2 - Thao tác với File");
        setSize(450, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblFile = new JLabel("Nhập tên tập tin:");
        lblFile.setBounds(20, 20, 110, 25);
        add(lblFile);

        txtFileName = new JTextField("D:\\Test.txt");
        txtFileName.setBounds(140, 20, 270, 25);
        add(txtFileName);

        JLabel lblChuoi = new JLabel("Nhập chuỗi:");
        lblChuoi.setBounds(20, 55, 110, 25);
        add(lblChuoi);

        txtNhapChuoi = new JTextField("1234567890");
        txtNhapChuoi.setBounds(140, 55, 270, 25);
        add(txtNhapChuoi);

        JLabel lblNoiDung = new JLabel("Nội dung file:");
        lblNoiDung.setBounds(20, 100, 110, 25);
        add(lblNoiDung);

        txtNoiDungFile = new JTextField();
        txtNoiDungFile.setBounds(140, 100, 270, 25);
        txtNoiDungFile.setEditable(false);
        add(txtNoiDungFile);

        btDocFileNhiPhan = new JButton("Đọc File nhị phân");
        btDocFileNhiPhan.setBounds(60, 145, 150, 30);
        add(btDocFileNhiPhan);

        btVietFileNhiPhan = new JButton("Ghi File nhị phân");
        btVietFileNhiPhan.setBounds(230, 145, 150, 30);
        add(btVietFileNhiPhan);

        btDocFileVanBan = new JButton("Đọc File văn bản");
        btDocFileVanBan.setBounds(60, 185, 150, 30);
        add(btDocFileVanBan);

        btVietFileVanBan = new JButton("Ghi File văn bản");
        btVietFileVanBan.setBounds(230, 185, 150, 30);
        add(btVietFileVanBan);

        btVietFileNhiPhan.addActionListener(e -> {
            try {
                File file = new File(txtFileName.getText().trim());
                FileOutputStream fo = new FileOutputStream(file);
                byte[] a = txtNhapChuoi.getText().getBytes();
                fo.write(a);
                fo.close();
                JOptionPane.showMessageDialog(this, "Ghi file nhị phân thành công!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        btDocFileNhiPhan.addActionListener(e -> {
            try {
                File file = new File(txtFileName.getText().trim());
                FileInputStream fi = new FileInputStream(file);
                byte[] a = new byte[fi.available()];
                fi.read(a);
                fi.close();
                txtNoiDungFile.setText(new String(a));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        btVietFileVanBan.addActionListener(e -> {
            try {
                FileWriter fw = new FileWriter(new File(txtFileName.getText().trim()));
                fw.write(txtNhapChuoi.getText());
                fw.close();
                JOptionPane.showMessageDialog(this, "Ghi file văn bản thành công!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        btDocFileVanBan.addActionListener(e -> {
            try {
                FileReader fr = new FileReader(new File(txtFileName.getText().trim()));
                StringBuffer sb = new StringBuffer();
                char[] ca = new char[5]; 
                while (fr.ready()) {
                    int len = fr.read(ca);
                    sb.append(ca, 0, len);
                }
                fr.close();
                txtNoiDungFile.setText(sb.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai2_2_DocGhiFile().setVisible(true));
    }
}