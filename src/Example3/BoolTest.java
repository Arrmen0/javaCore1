package Example3;

public class BoolTest {

    public static void main(String[] args) {
        boolean b;

        b = false;
        System.out.println("b havasr e " + b);
        b = true;
        System.out.println("b havasar e " + b);

        //boolyan arjeqy karox e verahskel if hramany

        if (b) System.out.println("ays kody ashxatum e");
        b = false;
        if (b) System.out.println("ays kod chi ashxatum");

        //hamematutyan arjeqy boolyan arjeq e

        System.out.println("10 > 9 havasar e " + (10 > 9));
    }
}
