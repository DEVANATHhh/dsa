class palindorme{

public static void main (String [] args){

      int number = 1221;
        int original = number;
        int reverse = 0;

        for (; number > 0; number = number / 10) {

            int digit = number % 10;      // get last digit
            reverse = reverse * 10 + digit;  // build reverse number
        }

        if (original == reverse) {
            System.out.println("It is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }

}
}