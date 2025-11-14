public class MyRandom {

    private static long seed = System.currentTimeMillis();
    private static long next() {
        seed = (seed * 6364136223846793005L + 1) & 0xFFFFFFFFFFFFL;
        long shifted = seed ^ (seed << 13);

        return shifted & 0x7FFFFFFFFFFFFFFFL;
    }

   

   
    public static int generateInt() {
        return (int)(next() % Integer.MAX_VALUE);
    }

   
    public static int generateInt(int max) {
        return (int)(next() % max);
    }


    public static int generateInt(int min, int max) {
        return min + (int)(next() % (max - min + 1));
    }

  

  
    public static double generateDouble() {
        return (next() % 1000000) / 1000000.0;
    }

   
    public static double generateDouble(double min, double max) {
        return min + ((next() % 1000000) / 1000000.0) * (max - min);
    }

 
    public static float generateFloat() {
        return (float)((next() % 1000000) / 1000000.0);
    }
}
