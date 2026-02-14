package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Greeting gm = ()->System.out.println("good afternoon");
        gm.greet();
//        Greeting gt = new Greeting() {
//            @Override
//            public void greet() {
//                System.out.println("good Afternoon");
//            }
//        };
//        gt.greet();
//        Calculation c = new Calculation();
//        c.compute(2,3,(a,b)->a*b);

    }
}