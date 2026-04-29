package org.example;

public class App {
    public static void main(String[] args){
        System.out.println("Hello Maven....");
        System.out.println("This is maven project");
        int num1=10;
        int num2=5;
        System.out.println("Sum of" +num1+"and"+num2+"is"+sum(num1,num2));
    }
    public static int sum(int x,int y){
        return x+y;
    }
}


