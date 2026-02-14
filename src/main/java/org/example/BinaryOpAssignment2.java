package org.example;

import java.util.Scanner;

public class BinaryOpAssignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n1 = sc.nextInt();
        System.out.println("Enter first number");
        double n1 = sc.nextInt();
        System.out.println("Enter second number");
        double n2 = sc.nextInt();
        while(true) {
            System.out.println("1.Addition");
            System.out.println("2.Subtraction");
            System.out.println("3.Division");
            System.out.println("4.Power");
            System.out.println("5.Exit");
            System.out.println("Enter your choice");
            int ch = sc.nextInt();
            MathOperation op=null;
            switch(ch) {
                case 1:
                    op = (x, y) -> (int) (x + y);

                    break;

                case 2:
                    op=(x,y)->(int) (x-y);

                    break;
                case 3:
                    op=(x,y)->(int) (x/y);

                    break;
                case 4:
                    op=(x,y)->(int) Math.pow(x,y);

                    break;
                case 5:
                    return;
            }
            if(op != null) {
                System.out.println("res: " + op.operate(n1, n2));
            }
        }


    }
}
