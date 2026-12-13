package example10;

public class Exception2 {

    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            System.out.println(10 / 0);

            System.out.println(numbers[10]);
        }catch (ArithmeticException e) {

            System.out.println("bajanman sxal");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("masivi indexi sxal");
        }
    }
}

//qani vor arajin gorcoxutyuny arajacnum e ArithmeticException
//erkrord gorcoxutyuny chi katarvi
//kkatarvi miayn ayn catch-y vory hapatasxanum e arajin arajacac sxalin