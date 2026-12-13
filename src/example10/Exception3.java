package example10;

public class Exception3 {

    public static void main(String[] args) {

        int salary = -500;

        if (salary <0) {
            throw new IllegalArgumentException ("Ashxatavarcy chi karox bacasakan linel");
        }

        System.out.println("Ashxatavarcy yndunvac e");
    }
}
//throw new IllegalArgumentException -> nshanakum e menq dzerqov stexcum enq Exception

//throw-i tramabanutyuny
//         |
//   salary = -500
//         |
//     salary < 0
//        |
//:throw IllegalArgumentEception

//throw-y ogtagorcvum e konkret Exception arajacnelu hamar;