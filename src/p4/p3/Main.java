package p4.p3;

public class Main {
    public static void main(String[] args) {
        int i=5;
        int j=8;
        if (j < 6) {
            if (i > 4){
                i = 6;
            }
        }
    }
}
/*
a)
Erste if-Abfrage nicht erfüllt. Dadurch wird die folgende if-Abfrage
nicht erreicht. i und j behalten ihre Werte bei.

b)
j = 4
i = 6

c)
3

d)


*/
