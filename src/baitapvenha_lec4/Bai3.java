/*
 Bài tập 3: Kiểm tra năm nhuận
Mô tả: Viết một chương trình để kiểm tra xem một năm do người dùng nhập vào có phải là năm nhuận hay không.
Gợi ý: Một năm là năm nhuận nếu nó thỏa mãn một trong hai điều kiện sau (sử dụng các toán tử logic && và ||):
Năm đó chia hết cho 4 nhưng không chia hết cho 100.
Hoặc năm đó chia hết cho 400.
Ví dụ:
Nhập: 2024
Kết quả: 2024 là năm nhuận
Nhập: 1900
Kết quả: 1900 không phải là năm nhuận
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap nam: ");
        int n=sc.nextInt();
        if(n%4==0&& n%100!=0 || n%400==0){
            System.out.println("Day la nam nhuan");
        }
        else {
            System.out.println("Day khong phai la nam nhuan");
        }
}
}
