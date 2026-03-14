public class Numbers{
    public static void main(String[] args) {
        // Check if command-line argument is provided
        if (args.length == 0) {
            System.out.println("Please provide a number as command-line argument");
            System.out.println("Usage: java Numbers <number>");
            return;
        }
        
        int number = Integer.parseInt(args[0]);
        
        int original = number;
        int reversed = 0;
        
        while(number > 0){
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number = number / 10;
        }
        
        if(original == reversed){
            System.out.println(original + " is a palindrome number");
        }
        else{
            System.out.println(original + " is not a palindrome number");
        }
    }
}
