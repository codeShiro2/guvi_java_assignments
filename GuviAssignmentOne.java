import java.util.Scanner;

public class GuviAssignmentOne {
  public static void main(String[] args) {

    //question no 1
    for(int i = 10; i <= 50; i++) {
      System.out.println(i);
    }

    int i = 10;

    while(i <= 50) {
      System.out.println(i);
      i++;
    }

    //question no 2
    System.out.println("enter int");
    Scanner sc = new Scanner(System.in);

    int num = sc.nextInt();

    if(num > 0) {
      System.out.println("Positive");
    }
    else if(num < 0) {
      System.out.println("Negative");
    }
    else {
      System.out.println("Zero");
    }

    //question no 3
    System.out.println("enter int");
    Scanner sc1 = new Scanner(System.in);

    int num1 = sc1.nextInt();
    int rev = 0;

    while(num1 > 0) {

      int rem = num1 % 10;
      rev = (rev * 10) + rem;
      num1 = num1 / 10;
    }

    System.out.println("Reversed Number = " + rev);

    //question no 4
    System.out.println("enter 3 int");
    Scanner sc2 = new Scanner(System.in);

    int a = sc2.nextInt();
    int b = sc2.nextInt();
    int c = sc2.nextInt();

    if(a <= b && a <= c) {
      System.out.println("Smallest number is: " + a);
    }
    else if(b <= a && b <= c) {
      System.out.println("Smallest number is: " + b);
    }
    else {
      System.out.println("Smallest number is: " + c);
    }

    //question no 5
    Scanner sc3 = new Scanner(System.in);

    double amount, discount = 0, finalAmount;

    System.out.print("Enter purchase amount: ");
    amount = sc3.nextDouble();

    if(amount < 500) {
      discount = 0;
    }
    else if(amount >= 500 && amount <= 1000) {
      discount = amount * 0.10;
    }
    else {
      discount = amount * 0.20;
    }

    finalAmount = amount - discount;

    System.out.println("Discount = " + discount);
    System.out.println("Final Payable Amount = " + finalAmount);

    //question no 6
    int k = 5;

    for(int ii = 1; ii <= k; ii++) {

      for(int j = 1; j <= k; j++) {

        if(j <= ii) {
          System.out.print((k - j + 1) + " ");
        }
        else {
          System.out.print((k - ii + 1) + " ");
        }
      }

      System.out.println();
    }
  }
}