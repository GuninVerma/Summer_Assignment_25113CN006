import java.util.*;

public class Day_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;

        // Question 1
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0 ;
        int d ;
        int temp = num ;
        while(num > 0){

            d = num%10 ;
            sum = sum + d ;
            num = num/10 ;

        }

        System.out.print("The sum of the digit of "+ temp +" is "+sum);

        // Question 2
        
        System.out.print("Enter any number: ");
        int n = sc.nextInt();
        int rev = 0 ;
        int digit ;
        int tem = n ;

        while(n > 0){

            digit = n%10 ;
            rev = rev*10 + digit ;
            n = n/10 ;

        }

        System.out.print("The reverse of "+ tem +" is "+rev);

        // Question 3

        System.out.print("Enter any number: ");
        int num1 = sc.nextInt() ;
        int mul = 1 ;
        int digits ;
        int tempe = num1 ;

        while(num1 > 0){

            digits = num1%10 ;
            mul = mul * digits ;
            num1 = num1/10 ;

        }

        System.out.print("The product of digit of "+tempe+" is "+mul);

        // Question 4

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int reverse = 0;
        int digit_num ;
        int temporary = number ;

        while(number > 0){

            digit_num = number%10 ;
            reverse = reverse * 10 + digit_num ;
            number = number/10 ;

        }
        if(reverse == temporary){

            System.out.println("Number is palindrome ");

        }
        else{

            System.out.println("Entered number is not palindrome");

        }


    }
}

