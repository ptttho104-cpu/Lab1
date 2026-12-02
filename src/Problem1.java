import java.io.FileWriter;
import java.io.IOException;

public class Problem1 {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("123.txt");
            fw.write("this is my pet");
            fw.close();
            System.out.println("Đã tạo và ghi file 123.txt thành công!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}