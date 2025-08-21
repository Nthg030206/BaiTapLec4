/*
 Viết một chương trình yêu cầu người dùng nhập độ dài của ba cạnh của một tam giác.
Trước tiên, kiểm tra xem ba cạnh này có thể tạo thành một tam giác hợp lệ hay không.
Điều kiện: Tổng độ dài của bất kỳ hai cạnh nào phải lớn hơn độ dài cạnh còn lại.
Nếu là một tam giác hợp lệ, xác định và in ra tam giác đó là:
Tam giác đều (cả ba cạnh bằng nhau),
Tam giác cân (hai cạnh bằng nhau),
hoặc Tam giác thường (không có cạnh nào bằng nhau).
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap canh a: ");
        int a=sc.nextInt();
        System.out.print("Nhap canh b: ");
        int b=sc.nextInt();
        System.out.print("Nhap canh c: ");
        int c=sc.nextInt();
        if(a+b>c && a+c>b && b+c>a){
            if(a==b && b==c){
                System.out.println("Day la tam giac deu");
            }
            else if(a==b||a==c||c==b ){
                System.out.println("Day la tam giac can");
            }
            else{
                System.out.println("day la tam giac thuong");
            }
           }
        else {
            System.out.println("Day khong phai la hinh tam giac");
        }
    }
}
