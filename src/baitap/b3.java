package baitap;

import java.util.Scanner;

public class b3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 float a = sc.nextFloat();
	     float b = sc.nextFloat();
		if (a==0) {
			if(b==0) {
				System.out.println("VO SO NGHIEM");
			}
			else {
				System.out.println("VO NGHIEM");
			}
		}
		else {
			float x = -b/a;
			System.out.printf("%.2f", x);
		}
	}

}
