package tech.mk.sort;

public class BubbleSort {
    public static void main(String[] args){
        int bubble[]={6,5,2,8,9,4};
        int size = bubble.length;
        int temp =0;

        System.out.println("before sorting");
        for (int bub:bubble ){
            System.out.print(bub+ " ");
        }

        for (int i=0;i<size;i++){
            for (int j=0;j<size-i-1;j++){
                if (bubble[j] > bubble[j+1])
                {
                    temp = bubble[j];
                    bubble[j] = bubble[j+1];
                    bubble[j+1]=temp;
                }
            }

             System.out.println();
            System.out.println("****************");
            for (int bub:bubble ){
                System.out.print(bub +" ");
            }
        }

        System.out.println();
        System.out.println("after sorting");
        for (int bub:bubble ){
            System.out.print(bub +" ");
        }
    }
}
