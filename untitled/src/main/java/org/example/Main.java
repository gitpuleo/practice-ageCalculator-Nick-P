package org.example;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age;

        System.out.print("Please input your age: ");
        age = scanner.nextInt();
        int yearsUntilCentenarrian = (100 - age);
        System.out.print("You will be 100 in " + yearsUntilCentenarrian + " years.");
    }
}