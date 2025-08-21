/*
 Viết một chương trình để giải phương trình bậc hai có dạng ax² + bx + c = 0.
Chương trình sẽ yêu cầu người dùng nhập vào ba hệ số a, b, và c. Dựa vào các giá trị này,
chương trình sẽ tính toán và xác định bản chất nghiệm của phương trình.
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap canh a: ");
        float a=sc.nextFloat();
        System.out.print("Nhap canh b: ");
        float b=sc.nextFloat();
        System.out.print("Nhap canh c: ");
        float c=sc.nextFloat();
        if(a==0){
            System.out.println("Giai phuong trinh bac nhat co gia tri x=: "+(-c/b));
        }
        else{
            float delta=(b*b)-4*a*c;
            if(delta<0){
                System.out.println("Phuong trinh vo nghiem");
            }
            else if(delta==0){
                System.out.println("Phuong trinh co nghiem kep: x1=x2= "+(-b)/(2*a));
            }
            else{
                System.out.println("Phuong trinh co hai nghiem phan biet");
                System.out.println("x1= "+(-b + Math.sqrt(delta))/(2*a));
                System.out.println("x2= "+(-b - Math.sqrt(delta)) / (2*a));
            }
        }
    }
}