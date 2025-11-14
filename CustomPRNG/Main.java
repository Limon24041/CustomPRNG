public class Main {
    public static void main(String[] args) {

        System.out.println("Random Int                : " + MyRandom.generateInt());
        System.out.println("Random Int (0–50)         : " + MyRandom.generateInt(10));
        System.out.println("Random Int (10–99)        : " + MyRandom.generateInt(20, 99));

        System.out.println("Random Double             : " + MyRandom.generateDouble());
        System.out.println("Random Double (0.0–1.0)   : " + MyRandom.generateDouble(0.5, 1.0));

        System.out.println("Random Float              : " + MyRandom.generateFloat());
    }
}
