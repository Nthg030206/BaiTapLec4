/*
 Bài tập 4: Máy tính đơn giản
Mô tả: Viết một chương trình máy tính đơn giản.
Chương trình yêu cầu người dùng nhập vào hai số nguyên và một toán tử (+, -, *, /).
Sau đó, chương trình sẽ thực hiện phép tính tương ứng và in ra kết quả.
Gợi ý:
Dựa trên bài học đã học, hãy sử dụng câu lệnh switch (hoặc match-case nếu dùng Python 3.10+).
Đừng quên xử lý trường hợp chia cho 0.
 */
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap a: ");
        int a= sc.nextInt();
        System.out.print("Nhap b: ");
        int b= sc.nextInt();
        System.out.println("Nhap toan tu: ");
        char dau= sc.next().charAt(0);        
        switch (dau){
            case '+': System.out.println(a+"+"+b+"= "+ (a+b));        
            break;
            case '-': System.out.println(a+"-"+b+"= "+ (a-b));        
            break;
            case '*': System.out.println(a+"*"+b+"= "+ (a*b));        
            break;
            case '/':  if(a==0||b==0){ 
                System.out.println("Nhap lai");}
            else{
                    System.out.println(a+"+"+b+"= "+ (a/b)); 
                    }
            break;
            default: System.out.println("Toan tu khong hop le");
        }
        }
    }

