package org.example;

import java.util.function.*;

public class UnaryBinary {
    public static void main(String[] args) {
//        Function<String,Integer> fun = s -> s.length();
//        Integer res = fun.apply("Srinitha");
//        System.out.println(res);


        Predicate<Integer> pre = (num) -> num > 5;
        Boolean b = pre.test(5);
        System.out.println(b);

        Consumer<String> con = msg-> System.out.println(msg);
        con.accept("hello");


        UnaryOperator<String> fun2 = String::toLowerCase;
        String res = fun2.apply("Srinitha");
        System.out.println(res);


        BinaryOperator<Integer> fun3 = Integer::sum;
        Integer res1 = fun3.apply(2,4);
        System.out.println(res1);


    }
}
