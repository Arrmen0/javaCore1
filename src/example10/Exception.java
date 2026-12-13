package example10;

public class Exception {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {
            int result = a / b;
            System.out.println(result);
        }catch (ArithmeticException e) {
            System.out.println("chi kareli bajanel 0 i");
        }

        System.out.println("cragiry sharunakvum e");
    }
}
//1. (try) porcum enq 10 bajanel 0 i;
//2. (Exception) sxal e arajanum ArithmeticException;
//3. (cathch) brnum enq sxaly ev mshakum: chi kareli bajanel 0 i;
//4. cragiry sharunakum  e ashxatel;

//try: sa ayn hatvacn e vortex texadrum enq kody, vori jamanak karox e sxal arajanal;

//cathch: ayn hatvacn e vortex brnum enq sxaly ev mshakum;

//ete try bloki mej Excepection e arajanum mnacac hrahangnery chen ashxatum,
//ev karavarumy poxancvum e catch blokin

//ArithmeticException: sa sxali tesakn e;
//e: popoxakanne vori mej pahvum e arajacac Exception obyekty;