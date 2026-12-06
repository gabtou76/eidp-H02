package H07.h3;

public class Main {
    public static void main(String[] args) {
        //a
        int n=12345678;
        int digits = 0;
        int[] a = {0,0,0,0,0,0,0,0,0};
        //b,c
        
        for(int i=0; n>0; digits++) {
            a[a.length-i-1] = n%10;
            n=(n - n%10)/10;
            i++;
        }
        System.out.println(digits);
        for(int i=0; i<a.length; i++) {
            System.out.println(a[i]);
        }
        /* digits=1;
        for(int i=9; n>i; i*10) {

        } */
    }
}
