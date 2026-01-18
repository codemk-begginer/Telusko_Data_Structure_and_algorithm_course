package tech.mk.search;

public class LinearSearch {
    public static void main(String... args){

        int numms[]={5,6,2,3,1,8,4};
        int target = 4;

        int result= linearSearch( numms, target);

        if(result!= -1){
            System.out.println("element found at index: " + result);
        }else{
            System.out.println("element not found");
        }

    }

    public static int linearSearch(int[] numms, int target) {
        int steps = 0;
        for (int i=0; i < numms.length; i++) {
            steps ++;
            if (numms[i] == target) {
                System.out.println("steps taken by linear :" +steps);
                return i;
            }
        }
        System.out.println("steps taken by linear :" +steps);
        return -1;
    }
}
