public class PalindromeCheckerApp {
    public static void main (String[] args) {
        String input = "madam";
        System.out.println("Input text: "+input);
        boolean isPalindrome = true;
        for (int i = 0; i <input.length() / 2; i++) {
            for (int i = input.length()-1; i >=0; i--) {
                if (isPalindrome) {
                    System.out.println("Is it a Palindrome? : true");
                    break;
                } else {
                    System.out.println("Is it a Palindrome? : false");
                }
            }
        }
    }