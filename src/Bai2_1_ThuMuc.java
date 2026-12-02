import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Bai2_1_ThuMuc extends JFrame {
    private JTextField txtpath, txtkytu;
    private JButton btnFile, btnlietke;
    private JList<String> list_file;
    private JFileChooser fcPath;

    public Bai2_1_ThuMuc() {
        setTitle("Bài 2.1 - Thao tác với thư mục");
        setSize(520, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Khởi tạo các thành phần giao diện
        JLabel lblPath = new JLabel("Nhập đường dẫn:");
        lblPath.setBounds(20, 20, 150, 25);
        add(lblPath);

        txtpath = new JTextField("C:\\Users");
        txtpath.setBounds(180, 20, 300, 25);
        add(txtpath);

        JLabel lblKyTu = new JLabel("Lọc bỏ file không chứa ký tự:");
        lblKyTu.setBounds(20, 55, 165, 25);
        add(lblKyTu);

        txtkytu = new JTextField();
        txtkytu.setBounds(180, 55, 150, 25);
        add(txtkytu);

        btnFile = new JButton("Chọn đường dẫn");
        btnFile.setBounds(340, 55, 140, 25);
        add(btnFile);

        btnlietke = new JButton("Liệt kê danh sách file");
        btnlietke.setBounds(20, 95, 155, 30);
        add(btnlietke);

        list_file = new JList<>();
        JScrollPane scrollPane = new JScrollPane(list_file);
        scrollPane.setBounds(180, 95, 300, 240);
        add(scrollPane);

        fcPath = new JFileChooser();

        // Sự kiện nút "Chọn đường dẫn"
        btnFile.addActionListener(e -> {
            fcPath.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if (fcPath.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    txtpath.setText(fcPath.getSelectedFile().getCanonicalPath());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, ex.toString());
                }
            }
        });

        // Sự kiện nút "Liệt kê danh sách file"
        btnlietke.addActionListener(e -> {
            File dir = new File(txtpath.getText().trim());
            File[] dsFile = dir.listFiles();

            if (dsFile == null) {
                JOptionPane.showMessageDialog(this, "Sai đường dẫn!");
            } else {
                try {
                    DefaultListModel<String> dm = new DefaultListModel<>();
                    String kyTuLoc = txtkytu.getText().trim();

                    for (File f : dsFile) {
                        String filename = f.getName();
                        // Nếu ô lọc trống thì hiện tất cả, ngược lại chỉ hiện file chứa ký tự đó
                        if (kyTuLoc.isEmpty() || filename.contains(kyTuLoc)) {
                            dm.addElement(filename);
                        }
                    }
                    list_file.setModel(dm);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.toString());
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai2_1_ThuMuc().setVisible(true));
    }
}