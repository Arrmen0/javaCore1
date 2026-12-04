package Example3;

public class Scope {

    public static void main(String[] args) {
        int x; // ays popoxakany hasaneli e bolorin
               //kody main metodic
        x = 10;
        if (x == 10){   //sksel nor shrjanak
            int y = 20;  //hasaneli e miayn kodi ays blocin
            //ays shrjanakum hasaneli en x-y ev y-
            System.out.println("x ev y: " + x + " " + y);
            x = y * 2;
        }
        //y = 100; //sxal!! popoxakany hasaneli che
        //ays shrjanakum, minchder popoxakan x-y nuynpes hasanelin e aysetex

        System.out.println("x-y havasar e " + x);
    }
}
