package org.example.FI;
import java.util.Scanner;

public class AssignmentDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();
        Display shout = input -> input.toUpperCase() + "!!!";
        Display sleep = input -> input + " :)";
        Display reverse = input -> new StringBuilder(input).reverse().toString();
        while(true) {
            System.out.println("1. Shout");
            System.out.println("2. Sleep");
            System.out.println("3. Reverse");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println(shout.apply(str));
                    break;
                case 2:
                    System.out.println(sleep.apply(str));
                    break;
                case 3:
                    System.out.println(reverse.apply(str));
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid");
            }
        }
    }
}
