package p4.p2;


public class Main {
    public static void main(String[] args) {
        int start = 15;
        int teiler = start/10;
        int rund = teiler + teiler + teiler + teiler + teiler + teiler + teiler + teiler + teiler + teiler;
        if(rund < start) {
            rund = rund + 10;
        }
        System.out.println(rund);
    }
}

/* public class Main {
    public static void main(String[] args) {
        int start = 0;
        int rund = 5;
        if (start%10 == 0) {
            rund = start;
            System.out.println(rund);    
        } else {
            int add = 10 - start%10;
            rund = start + add;
            System.out.println(rund);

        }
        
    }
}
 */