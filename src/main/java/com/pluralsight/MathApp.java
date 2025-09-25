package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        //1
        double BobSalary = 99000;
        double GarySalary = 101250;
        double HighestSalary;

        HighestSalary = Math.max(BobSalary, GarySalary);
        System.out.println("the highest salary is " + HighestSalary);
        System.out.println();
        //2
        double Car_P = 34000;
        double Truck_P = 40102;
        double Cheaper;

        Cheaper = Math.min(Car_P, Truck_P);
        System.out.println("the cheapest vehicle is " + Cheaper);
        System.out.println();

        //3
        double R = 7.25;
        double A = Math.PI * (R * R);
        System.out.println("The area of the circle is " + A);
        System.out.println();
        //4
        int num = 5;
        System.out.println("The square root of " + num + " is " + Math.sqrt(num));
        System.out.println();
        //5
        int x1 = 5;
        int y1 = 10;
        int x2 = 85;
        int y2 = 50;

        double dis = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("The distance between the points is: " + dis);
        System.out.println();

        //6
        double number = -3.8;
        double Pval = Math.abs(number);
        System.out.println("The absolute value of " + number + " is " + Pval );
        System.out.println();
        //7
        double randomNum = Math.random();
        System.out.println("Random number between 0 and 1: " + randomNum);
        System.out.println();
        //8
        double Days = 24;
        double hours = 24 * Days;
        double min = 60 * hours;
        double sec = 60 * min;
        double milsec = 1000 * sec;

        System.out.println("There are " + min + " minutes in " + Days + " days or " + milsec + " milliseconds in " + Days + " days");



    }
}

