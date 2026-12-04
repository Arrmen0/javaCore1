package Example3;

public class LifeTime {

    public static void main(String[] args) {
        int x;

        for (x = 0; x < 3; x++) {
            int y = - 1;  //y popoxakany skzbnarjeqavorvum e amen angam erb ayn mtnum e kodi bloc
            System.out.println("y havasar e: " + y);
                               //aystex misht artacvum e -1 arjeqy
            y =100;
            System.out.println("y hima havasar e: " + y);
        }
    }
}
