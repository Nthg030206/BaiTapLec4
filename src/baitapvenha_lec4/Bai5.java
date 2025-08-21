/*
 Bài tập 5: Ngày trong tuần
Mô tả: Yêu cầu người dùng nhập một số từ 1 đến 7. 
Viết chương trình sử dụng câu lệnh switch để in ra ngày tương ứng trong tuần:
1: Chủ nhật
2: Thứ hai
3: Thứ ba
4: Thứ tư
5: Thứ năm
6: Thứ sáu
7: Thứ bảy
Nếu người dùng nhập một số không hợp lệ (ngoài khoảng 1–7), hãy in ra thông báo lỗi.
Gợi ý: Đây là ứng dụng kinh điển của switch. Đảm bảo sử dụng break sau mỗi case,
và có default để xử lý giá trị không hợp lệ.
*/
package baitapvenha_lec4;
import java.util.Scanner;
public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so(1-7): ");
        int n=sc.nextInt();
        switch(n){
            case 1: System.out.println("Chu nhat");
            break;
            case 2: System.out.println("Thu hai");
            break;
            case 3: System.out.println("Thu ba");
            break;
            case 4: System.out.println("Thu tu");
            break;
            case 5: System.out.println("Thu nam");
            break;
            case 6: System.out.println("Thu sau");
            break;
            case 7: System.out.println("Thu bay");
            break;
            default: System.out.println("Gia tri khong hop le");
        }
                
    }  
}
