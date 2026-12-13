package example10;

import java.lang.Exception;

public class  Exception4{

    static void chackAge (int age) throws Exception {
        if (age < 18) {
            throw new Exception("tariqy bavarar che");
        }
        System.out.println("tuylatrvac e");
    }

    public static void main(String[] args) {

        try {
            chackAge(15);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
//throw                                                 //throws
//arajacnum e Exception                        haytararum e hnaravor Exception-y
//grvum e metodi nersum                        grvum e metodi haytararutyan mej
//throw new Exception()                              throws Exception

//throw -> es hima sxal em arajacnelu

//throws -> ays metody karox e sxal arajacnel,  zgushacnum em