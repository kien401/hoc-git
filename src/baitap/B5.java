package baitap;

import java.util.Scanner;

public class B5 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	float a = sc.nextFloat();
    float b = sc.nextFloat();
    float c = sc.nextFloat();
    if ( a+ b < c || a +c < b || b + c <a ) {
    	System.out.println("KHONG PHAI TAM GIAC");
    }
    else if (a==b && a==c) {
    	System.out.println("TAM GIAC DEU");
    	}
    else if (Math.pow(a, 2)+ Math.pow(b, 2)== Math.pow(c, 2) ||
    		Math.pow(c, 2)+ Math.pow(b, 2)== Math.pow(a, 2)  ||
    		Math.pow(a, 2)+ Math.pow(c, 2)== Math.pow(b, 2)) {
    	System.out.println("TAM GIAC VUONG");
    }
    else if(a==b || b ==c || a==c) {
    	System.out.println("TAM GIAC CAN");
    }
    else if (Math.pow(a, 2)+ Math.pow(b, 2)== Math.pow(c, 2) && a==b ||
    		Math.pow(c, 2)+ Math.pow(b, 2)== Math.pow(a, 2)  && c==b ||
    		Math.pow(a, 2)+ Math.pow(c, 2)== Math.pow(b, 2) && a==c ) {
    	System.out.println("TAM GIAC VUONG CAN");
    }
    else {
    	System.out.println("TAM GIAC THUONG");
    }
}
}

