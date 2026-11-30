 package HomeWorkk;

public class Homework1 {

    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        if (x > y) {
            System.out.println("x-ը մեծ է y-ից");
        } else if (y > x) {
            System.out.println("y-ը մեծ է x-ից");
        } else {
            System.out.println("x-ը և y-ը հավասար են");
        }
        System.out.println("առաջին 5 բնական թվերը");

        for (int i = 1; i <=5 ; i++) {
            System.out.println(i);
        }
        int a = 5;
        int b = 7;

        System.out.println("Գումարը = " + (a + b));

        int n = 3;

        System.out.println("3-ի բազմապատկման աղյուսակը");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));

        }

        }

    }