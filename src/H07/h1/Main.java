package H07.h1;

public class Main {
    public static void main(String[] args) {
        /* 
        a
        Die Wild Schleife wird ausgefüllt, da die Bedingung X kleiner gleich zehn für X = null erfüllt ist. Dadurch wird die White Schleife das erste Mal ausgefüllt führt. Die Weiherschleife wird so lange ausgeführt, bis die Bedingung nicht mehr wahr ist. Dies ist der Fall, wenn X größer als zehn ist dies ist der Fall, nachdem der Inhalt der Wild Schleife zehnmal so elf mal ausgeführt wurde.
        b
        *//* 
       int x=11;
       for(int i=1; i<=x; i++ ) {
        System.out.println(i); */
        //c
        int x=1;
        do {
            System.out.println(x);
            x++;
       } while(x<=11);
    }
}
