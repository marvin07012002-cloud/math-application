package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        //Question 1:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results
        // ex: System.out.println("The answer is " + answer);
        // REPEAT FOR NEXT EXERCIses

        double bobSalary = 112000.00;
        double garySalary = 128500.99;
        double highestSalary = Math.max(garySalary, bobSalary);
        System.out.println("The highest salary is " + highestSalary);

        double carPrice = 51000.00;
        double truckPrice = 70000.00;
        double smallestNumber = Math.min(carPrice,truckPrice);
        System.out.println("The smallest number is " + smallestNumber);

        double radius = 7.25;
        double area = Math.PI * radius * radius;
        System.out.println("the area is " + area);

        double squareRoot = 5.0;
        double resultSquareRoot = Math.sqrt(squareRoot);
        System.out.println("The square root of " +  squareRoot + " is " + resultSquareRoot);

        double x1 = 5;
        double y1 = 85;
        double x2 =  10;
        double y2 = 50;
        double distance = Math.sqrt(
                (x2 - x1) * (x2 - x1) +
                (y2 - y1) * (y2 - y1)
        );
        System.out.println("the distance is " + distance);

        double numberAbsolute = -3.5;
        double resultAbsolute = Math.abs(numberAbsolute);
        System.out.println("The absolute number of " + numberAbsolute + " is " + resultAbsolute);











    }
}
