package baitap;

import java.util.Scanner;

public class b6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		float n = Float.parseFloat(sc.nextLine());
		double money = 0;
		if (n > 0 && n < 50) {
			money = 1806 * n;
		} else if (n < 100) {
			money = 1806 * 50 + (n - 50) * 1866;
		} else if (n < 200) {
			money = 1806 * 50 + 50 * 1866 + (n - 100) * 2167;
		} else if (n < 300) {
			money = 1806 * 50 + 50 * 1866 + 100 * 2167 + (n - 200) * 2729;
		} else if (n < 400) {
			money = 1806 * 50 + 50 * 1866 + 100 * 2167 + 100 * 2729 + (n - 300) * 3050;
		} else {
			money = 1806 * 50 + 50 * 1866 + 100 * 2167 + 100 * 2729 + 300 * 3050 + (n - 400) * 3151;
		}
		System.out.printf("%.0f" , money);
	}

}
