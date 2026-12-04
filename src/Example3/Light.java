package Example3;

public class Light {

    public static void main(String[] args) {

        int lightSpeed;
        long days;
        long secounds;
        long distance;

        lightSpeed = 186000;  // motavorapes luysi aragutyuny, mil v sekundu

        days = 1000; // cuyc enq talis orva qanakutyuny

        secounds = days * 24 * 60 * 60; // poxakerpel varkyanneri

        distance = lightSpeed * secounds; // parzum enq heravorutyuny

        System.out.println("za " + days);
        System.out.println(" dney sveta praydyot okolo ");
        System.out.println(distance + " mil.");


    }
}
