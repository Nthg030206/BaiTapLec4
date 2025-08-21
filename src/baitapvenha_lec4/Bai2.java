/*
 Bài tập 2: Phân loại nhóm tuổi
Mô tả: Viết một chương trình yêu cầu người dùng nhập vào độ tuổi của một người.
Dựa trên độ tuổi, chương trình sẽ in ra nhóm tuổi tương ứng:
Từ 0 đến 12: Trẻ em
Từ 13 đến 19: Thiếu niên
Từ 20 đến 59: Người lớn
Từ 60 trở lên: Người cao tuổi
Gợi ý: Sử dụng chuỗi câu lệnh if - else if - else.
Ví dụ:
Nhập: 25
Kết quả: Người lớn
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so tuoi: ");
        int t= sc.nextInt();
        if(t>=0 && t<=12){
            System.out.println("Tre em");
        }
        else if(t>=13&&t<=19){
            System.out.println("Thieu nien");
        }
        else if(t>=20 && t<=59){
            System.out.println("Nguoi lon");
        }
        else{
            System.out.println("Nguoi cao tuoi");
        }}
        }

