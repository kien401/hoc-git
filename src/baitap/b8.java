package baitap;

import java.util.Scanner;

public class b8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String khuVuc = sc.next();
		int doiTuong = sc.nextInt();
		double toan = sc.nextDouble();
        double ly = sc.nextDouble();
        double hoa = sc.nextDouble();
        double diemKV=0;
        double diemDT=0;
        if (khuVuc.equals("A")) {
            diemKV = 2;
        } else if (khuVuc.equals("B")) {
            diemKV = 1;
        } else if (khuVuc.equals("C")) {
            diemKV = 0.5;
        } else {  
            diemKV = 0;
        }
        if (doiTuong == 1) {
            diemDT = 2.5;
        } else if (doiTuong == 2) {
            diemDT = 1.5;
        } else if (doiTuong == 3) {
            diemDT = 1;
        } else { 
            diemDT = 0;
        }
        if (toan < 1 || ly < 1 || hoa < 1) {
            System.out.println("Rớt vì có điểm liệt");
            return;
        }

        double tong = toan + ly + hoa + diemKV + diemDT;

        
        if (tong >= 20) {
            System.out.println("Đậu");
        } else {
            System.out.println("Rớt");
        }
	}

}
