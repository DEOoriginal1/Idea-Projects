import java.util.Scanner;

public class CreditCardValidator{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Hello, kindly enter card details to verify: ");
        String cardNumber = input.nextLine();
  

            System.out.println("**************************************");
            System.out.println("**Credit Card Type: " + cardType(cardNumber));
            System.out.println("**Credit Card Number: " + cardNumber);
            System.out.println("**Credit Card Digit Length: " + cardNumber.length());
            System.out.println("**Credit Card Validity Status: " + status(cardNumber));
            System.out.println("**************************************");   
        


    }

    static String status(String cardNumber){

        if(isValid(cardNumber)){

            return "Valid";

        }
        
        return "Invalid";

    }

    static String cardType(String cardNumber){

        if(cardNumber.charAt(0) == '4'){
    
            return "Visa Card";

    }


        if(cardNumber.charAt(0) == '5'){

            return "MasterCard";

        }

        if(cardNumber.charAt(0) == '3' && cardNumber.charAt(1) == '7'){

            return "American Express Card";

        }

        if(cardNumber.charAt(0) == '6'){

            return "Discover Card";

        }

        return "Unknown Card";

    }

    static int additionOfEven(String cardNumber) {


        int sum = 0;

        for(int index = cardNumber.length()-2; index >= 0; index = index - 2){

            int digit = cardNumber.charAt(index) - '0';

            int multiply = digit * 2;

            int oneDigit = getOneDigit(multiply);

            sum = sum + oneDigit;

        }

        return sum;


    }

    static int getOneDigit(int number){

        if(number < 10){

            return number;
        }

        int moreThan = number / 10;
        int single = number % 10;

        int answer = moreThan + single;


        return answer;

    }

    static int additionOfOdd(String cardNumber){

        int sum = 0;

        for(int index = cardNumber.length()-1; index >= 0; index = index - 2){

            int digit = cardNumber.charAt(index) - '0';             

            sum = sum + digit;

        }

        return sum;

    }

    static boolean isValid(String cardNumber){

        int length = cardNumber.length();

        if(length < 13 || length > 16){

            return false;

        }

        int total = additionOfEven(cardNumber) + additionOfOdd(cardNumber);

        return total % 10 == 0;


    }



}
