package org.example;

public class Calculation {
    public void compute(int a, int b,MathOperation op){
        int result=op.operate(a,b);
        System.out.println(result);
    }
}
