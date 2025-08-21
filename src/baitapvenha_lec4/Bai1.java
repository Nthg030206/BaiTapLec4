/*
 Bài tập 1: Kiểm tra số chẵn hay lẻ
Mô tả: Viết một chương trình yêu cầu người dùng nhập vào một số nguyên. 
Chương trình sẽ xác định và in ra màn hình xem số đó là số chẵn hay số lẻ.
Gợi ý: Sử dụng câu lệnh if-else và toán tử chia lấy dư %.
Một số được coi là chẵn nếu nó chia hết cho 2 (tức là dư bằng 0).
Ví dụ:
Nhập: 7
Xuất: 7 là một số lẻ
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so: ");
        int n= sc.nextInt();
        if(n%2==0){
            System.out.println("So chan");
        }
        else{
            System.out.println("So le");
        }
    }
    
}
