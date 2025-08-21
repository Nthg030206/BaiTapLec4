/*
 Nếu số đó lớn hơn hoặc bằng 0, thì giá trị tuyệt đối chính là bản thân nó;
nếu nhỏ hơn 0, thì giá trị tuyệt đối là số đối của nó.
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so: ");
        int x=sc.nextInt();
        if(x<0){
            System.out.println("Gia tri tuyet doi la "+(-x));
        }
        else{
            System.out.println("Gia tri tuyet doi la "+x);
        }
    }  

}
