package baitap;

import java.util.Scanner;

public class b7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int day = sc.nextInt();
		int month = sc.nextInt();
		int year = sc.nextInt();
		int daysInMonth = 0;
		if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
			daysInMonth = 31;
		} else if (month == 4 || month == 6 || month == 9 || month == 11) {
			daysInMonth = 30;
		} else 
			if (month == 2) {

			if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
				daysInMonth = 29;
			} else {
				daysInMonth = 28;
			}
		}
		if (day >= daysInMonth) {
			month++;
			day = 1;
		} else {
			day++;
		}
		if (month > 12) {
			month = 1;
			year++;
		}
		System.out.printf("%02d/%02d/%04d", day, month, year);
	}

}
