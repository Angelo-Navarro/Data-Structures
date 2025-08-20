public class DS0_CH3 {
    public static int[] fewest (int cents){
        int[] categories = new int[10];
        // pennies, nickels, dimes, quarters, ones, fives, tens, twenties, fifties, and hundreds
        
            if (cents/10000 != 0){
                categories[9] = cents/1000;
                cents = cents - (1000*categories[9]);
            }
            if (cents/5000 != 0){
                categories[8] = cents/5000;
                cents-= 5000*categories[8];
            }
            if (cents/2000 != 0){
                categories[7] = cents/2000;
                cents -= 2000*categories[7];
            }
            if (cents/1000 != 0){
                categories[6] = cents/1000;
                cents-= 1000*categories[6];
            }
            if (cents/500 != 0){
                categories[5] = cents/500;
                cents-= 500*categories[5];
            }
            if (cents/100 != 0){
                categories[4] = cents/100;
                cents-=100*categories[4];
            }
            if (cents/25 != 0){
                categories[3] = (int) cents/25;
                cents-= 25*categories[3];
            }
            if (cents/10 != 0){
                categories[2] = (int) cents/10;
                cents-= 10*categories[2];
            }
            if (cents/5 != 0){
                categories[1] = (int) cents/5;
                cents-= 5*categories[1];
            }
            if (cents/1 != 0){
                categories[0] = (int) cents/1;
                cents -= 1*categories[0];
            }

        return categories;
    }
}
