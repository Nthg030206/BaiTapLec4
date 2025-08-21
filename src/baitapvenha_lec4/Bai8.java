/*
 Bài tập 8: Xác định phần tư tọa độ
Mô tả: Dựa theo ví dụ trên slide, viết một chương trình yêu cầu người dùng nhập vào tọa độ (x, y) của một điểm.
Chương trình sẽ xác định điểm nằm ở phần tư thứ mấy (1, 2, 3 hoặc 4),
hoặc nếu điểm nằm trên trục tọa độ thì in ra thông báo phù hợp.
Gợi ý: Sử dụng cấu trúc if - else if và kết hợp điều kiện bằng toán tử logic && (trong Python là and).
Các phần tư:
Phần tư 1: x > 0 và y > 0
Phần tư 2: x < 0 và y > 0
Phần tư 3: x < 0 và y < 0
Phần tư 4: x > 0 và y < 0
Nếu x = 0 hoặc y = 0, điểm nằm trên trục tọa độ
Ví dụ:
Nhập: x = -4.2, y = 17.3  
Kết quả: Điểm nằm ở phần tư thứ 2
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap x: ");
        float x=sc.nextFloat();
        System.out.print("Nhap y: ");
        float y=sc.nextFloat();
        if(x > 0 && y > 0){
            System.out.println("Diem nam o phan tu thu 1");
        }
        else if(x < 0 && y > 0){
        System.out.println("Diem nam o phan tu thu 2");
        } 
        else if(x < 0 && y < 0){
        System.out.println("Diem nam o phan tu thu 3");
    }
        else if(x > 0 && y < 0){
                System.out.println("Diem nam o phan tu thu 4");
                }
        else{
                if(x==0||y==0){
                System.out.println("Diem nam tren truc toa do");
                }
                }
    }       
 
    
}
