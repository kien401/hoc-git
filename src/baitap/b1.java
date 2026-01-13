package baitap;

import java.util.Scanner;

public class b1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = Integer.parseInt(sc.nextLine());
		if (n%400==0 || n % 4==0 && n %100!=0) {
		System.out.println("Yes");
		}
       else {
    	   System.out.println("No");
       }
}
}

	
