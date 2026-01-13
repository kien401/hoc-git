package baitap;

import java.util.Scanner;

public class b10 {

	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int credit = sc.nextInt();
		double GPA_last_sem = sc.nextDouble();
		String major = sc.next();
		String hasDebt = sc.next();
		double money = 0;
		if (credit > 0 && credit <= 10) {
			money = credit * 800;

		} else if (credit <= 18) {
			money = 10 * 800 + (credit - 10) * 900;
		} else {
			money = 10 * 800 + 8 * 900 + (credit-18) * 1000;
		}
		if (credit > 30) {
			System.out.println("INVALID");
		}
		if (hasDebt.equalsIgnoreCase("NO")) {
		if (GPA_last_sem >= 8.0) {
			money = money * 0.9;

		}  if (major.equals("CNTT")) {
			money = money * 0.95;

		}
		}
		
       System.out.println(money);
	
}
}
