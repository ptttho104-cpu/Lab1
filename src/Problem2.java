import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Problem2 {
    public static void main(String[] args) {
        Random rand = new Random();
        try {
            FileWriter fw = new FileWriter("array.txt");
            for (int i = 0; i < 100; i++) {
                int num = rand.nextInt(100) + 1; // Tạo số ngẫu nhiên từ 1 đến 100
                fw.write(num + " ");             // Ghi số cách nhau bởi dấu cách
            }
            fw.close();
            System.out.println("Đã tạo và ghi 100 số vào file array.txt thành công!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}