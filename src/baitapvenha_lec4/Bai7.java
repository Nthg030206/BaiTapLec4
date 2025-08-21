/*
 Bài tập 7: Tìm số lớn nhất trong ba số
Mô tả: Viết một chương trình yêu cầu người dùng nhập vào ba số nguyên. 
Chương trình sẽ tìm và in ra số lớn nhất trong ba số đó.
Gợi ý:
Bạn có thể dùng cấu trúc if-else lồng nhau hoặc kết hợp if với toán tử logic && (and trong Python).
Ví dụ:
Nhập: 15, 29, 12  
Kết quả: Số lớn nhất là 29
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap a: ");
        int a= sc.nextInt();
        System.out.print("Nhap b: ");
        int b= sc.nextInt();
        System.out.print("Nhap c: ");
        int c= sc.nextInt();
        if(a>b&&a>c){
            System.out.println("So lon nhat la a= "+a);
        }
        else if(b>a&& b>c){
            System.out.println("So lon nhat la b= "+b);
        }
        else {
            System.out.println("So lon nhat la c= "+c);
        }
        
    } 
}
