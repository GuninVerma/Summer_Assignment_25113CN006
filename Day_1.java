import java.util.*;
public class Day_1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in) ;
        // Question 1
        
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int sum = 0 ;
        for(int i = 1 ; i <= n ; i++){

            sum = sum + i ;

        }

        System.out.print("The sum of the first "+n+" natural number is: "+sum);

        // Question 2

        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        for(int i = 1 ; i <= 10 ; i++){

            System.out.println(num +"*"+ i + "=" + i*num);

        }

        // Question 3

        System.out.print("Enter a number: ");
        int num1 = sc.nextInt();
        int factorial = 1 ;

        if(num1 == 0 || num1 == 1){
            factorial = 1 ;
        }
        else{
            
            for(int i = 1 ; i <= num1 ; i++){
                
                factorial = factorial * i ;
                
            }
            System.out.print("Factorial of "+num1+" is "+ factorial);
            
        }

        // Question 4

        System.out.print("Enter any number: ");
        int number = sc.nextInt();
        int count = 0 ;

        while(number > 0){

            number = number / 10 ;
            count ++ ;

        }
        System.out.print("The number of digit is "+count);





        



    }
}
