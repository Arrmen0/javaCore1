package example10;

public class Exception6 {

    public static void main(String[] args) {

        try {
            int a = 10 / 2;
            System.out.println("jisht e");
        } catch (ArithmeticException e) {
            System.out.println("chi bajanvum");
        }
        System.out.println("hajoxutyun");
    }
}

//ete try-i meji kody jsiht e uremn catch-y chi ashxati
