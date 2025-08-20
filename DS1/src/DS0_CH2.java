public class DS0_CH2 {
    public static void commonNeighbors (int[] list) {
        int[] copy = new int[list.length];
        for (int x = 0; x < list.length; x++) {
            copy[x] = list[x];
        }
        if (list.length == 1) {
            list[0] = 0;
        } else {
            for (int x = 0; x < list.length; x++) {
                if (x == 0) {
                    if (copy[x] != copy[x + 1])
                        list[x] = 0;
                } else if (x == list.length - 1) {
                    if (copy[x] != copy[x - 1])
                        list[x] = 0;
                } else {
                    if (copy[x] != copy[x - 1] && copy[x] != copy[x + 1])
                        list[x] = 0;
                }
            }
        }
    }
}
