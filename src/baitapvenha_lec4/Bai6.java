/*
Bài tập 6: Xếp loại học lực
Mô tả: Yêu cầu người dùng nhập vào điểm trung bình (thang điểm 10).
Dựa vào điểm số, chương trình sẽ đưa ra xếp loại học lực tương ứng:
9.0 - 10: Xuất sắc (Excellent)
8.0 - 8.9: Giỏi (Good)
6.5 - 7.9: Khá (Fair)
5.0 - 6.4: Trung bình (Average)
Dưới 5.0: Yếu (Fail)
Gợi ý: Sử dụng cấu trúc if - else if để kiểm tra từng khoảng điểm.
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap diem trung binh (thang diem 10): ");
        float dtb=sc.nextFloat();
        if(dtb>=9.0 && dtb <=10){
            System.out.println("xuat sac");
        }
        else if(dtb>=8.0 && dtb<=8.9){
            System.out.println("Gioi");
        }
        else if(dtb>=6.5 && dtb <=7.9){
            System.out.println("Kha");
        }
        else if(dtb >=5.0 && dtb <=6.4){
            System.out.println("Trung binh");
        }
        else if(dtb>=0 && dtb<=5.0) {
            System.out.println("Yeu");
        }
        else {
            System.out.println("So diem khong hop le");
        }
    }
}
