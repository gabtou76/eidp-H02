package H07.h2;

public class Main {
    public static void main(String[] args) {
        int[] numbers = {-1, 0, 1, 2};
        //a
        /* for(int i = 0; i < numbers.length; i++ ) {
            numbers[i] = numbers[i] * 2;
            System.out.println(numbers[i]);
        } */
       //b
       for(int i = 0; i < numbers.length; i++) {
        if(numbers[i]%2 != 0) {
            numbers[i] = numbers[i] * 2;
        }
        System.out.println(numbers[i]);
       }
    }
}
