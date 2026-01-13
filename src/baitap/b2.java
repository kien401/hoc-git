package baitap;

import java.util.Scanner;

public class b2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		float x = Float.parseFloat(sc.nextLine());
		if (x>=9.0) {
			System.out.println("XUAT XAC");
		}
		else if (x>=8.0) {
			System.out.println("GIOI");
		}
		else if (x>=7.0) {
			System.out.println("KHA");
		}
		else if (x>=5.0) {
			System.out.println("TRUNG BINH");
		}
		else {
			System.out.println("YEU");
		}
	}

}
