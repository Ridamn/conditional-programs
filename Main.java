import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q1
        int age = sc.nextInt();
        int height = sc.nextInt();
        if (age >= 12 && height >= 150) System.out.println("Eligible for the ride");
        else System.out.println("Not eligible for the ride");

        // Q2
        int late_days = sc.nextInt();
        int fine;
        if (late_days <= 5) fine = 5;
        else if (late_days <= 10) fine = 10;
        else fine = 15;
        System.out.println("Fine: ₹ " + fine);

        // Q3
        int marks = sc.nextInt();
        char grade;
        if (marks >= 90) grade = 'A';
        else if (marks >= 80) grade = 'B';
        else if (marks >= 70) grade = 'C';
        else if (marks >= 60) grade = 'D';
        else grade = 'F';
        System.out.println("Grade: " + grade);

        // Q4
        int temp = sc.nextInt();
        if (temp < 0) System.out.println("Freezing");
        else if (temp <= 10) System.out.println("Very Cold");
        else if (temp <= 20) System.out.println("Cold");
        else if (temp <= 30) System.out.println("Warm");
        else System.out.println("Hot");

        // Q5
        age = sc.nextInt();
        double price = 20;
        if (age < 12) price *= 0.5;
        else if (age >= 60) price *= 0.7;
        System.out.println("Final Ticket Price: ₹ " + price);

        // Q6
        int magic = 7;
        int guess = sc.nextInt();
        if (guess < magic) System.out.println("Too low!");
        else if (guess > magic) System.out.println("Too high!");
        else System.out.println("Congratulations! Correct guess");

        // Q7
        int amount = sc.nextInt();
        double discount;
        if (amount >= 3000) discount = 0.30;
        else if (amount >= 2000) discount = 0.20;
        else if (amount >= 1000) discount = 0.10;
        else discount = 0;
        System.out.println("Final Price: ₹ " + (amount - amount * discount));

        // Q8
        int year = sc.nextInt();
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println("Leap Year");
        else System.out.println("Not a Leap Year");

        // Q9
        int salary = sc.nextInt();
        int credit_score = sc.nextInt();
        if (salary >= 3000 && credit_score >= 700)
            System.out.println("Eligible for loan");
        else System.out.println("Not eligible for loan");

        // Q10
        int years = sc.nextInt();
        salary = sc.nextInt();
        double bonus;
        if (years < 5) bonus = 0;
        else if (years <= 10) bonus = salary * 0.10;
        else bonus = salary * 0.20;
        System.out.println("Bonus Amount: ₹ " + bonus);

        // Q11
        int balance = 1000;
        int choice = sc.nextInt();
        if (choice == 1) System.out.println("Balance: ₹ " + balance);
        else if (choice == 2) {
            int amt = sc.nextInt();
            balance += amt;
            System.out.println("Updated Balance: ₹ " + balance);
        } else if (choice == 3) {
            int amt = sc.nextInt();
            if (amt <= balance) {
                balance -= amt;
                System.out.println("Updated Balance: ₹ " + balance);
            } else System.out.println("Insufficient balance");
        } else System.out.println("Invalid option");

        // Q12
        int hour = sc.nextInt();
        if (hour >= 5 && hour < 12) System.out.println("Good Morning");
        else if (hour < 17) System.out.println("Good Afternoon");
        else if (hour < 21) System.out.println("Good Evening");
        else System.out.println("Good Night");

        // Q13
        double c = sc.nextDouble();
        double f = (c * 9 / 5) + 32;
        System.out.println("Fahrenheit: " + f);
        if (c > 30) System.out.println("Hot");
        else if (c >= 15) System.out.println("Moderate");
        else System.out.println("Cold");

        // Q14
        int num = sc.nextInt();
        if (num % 2 == 0) System.out.println("Even");
        else System.out.println("Odd");

        // Q15
        num = sc.nextInt();
        if (num > 0) System.out.println("Positive");
        else if (num < 0) System.out.println("Negative");
        else System.out.println("Zero");

        // Q16
        int a = sc.nextInt();
        int b = sc.nextInt();
        int d = sc.nextInt();
        System.out.println("Largest: " + Math.max(a, Math.max(b, d)));

        // Q17
        char ch = sc.next().toLowerCase().charAt(0);
        if ("aeiou".indexOf(ch) != -1) System.out.println("Vowel");
        else System.out.println("Consonant");

        // Q18
        String password = "python123";
        String user_pass = sc.next();
        if (user_pass.equals(password)) System.out.println("Password Matched");
        else System.out.println("Incorrect Password");

        // Q19
        num = sc.nextInt();
        if (num % 5 == 0 && num % 11 == 0)
            System.out.println("Divisible by both 5 and 11");
        else System.out.println("Not divisible by both");

        // Q20
        ch = sc.next().charAt(0);
        if (Character.isUpperCase(ch)) System.out.println("Uppercase Letter");
        else if (Character.isLowerCase(ch)) System.out.println("Lowercase Letter");
        else if (Character.isDigit(ch)) System.out.println("Digit");
        else System.out.println("Special Character");
    }
}
