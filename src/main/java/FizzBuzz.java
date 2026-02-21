public class FizzBuzz {
    public static String fizzbuzz(int n) {
        String text = "";
        if(n % 3 == 0){
            text += "Fizz";
        }
        if(n % 5 == 0){
            text += "Buzz";
        }
        if(!text.isEmpty()) return text;
        return "" + n;
    }
}