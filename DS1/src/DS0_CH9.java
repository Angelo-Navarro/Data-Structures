public class DS0_CH9 {
    public static int summation (int a, int b){
        if (a == b){
            return a;
        }
        else
            return a + summation (a+1, b);
    }
}
