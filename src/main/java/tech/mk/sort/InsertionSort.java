package tech.mk.sort;

public class InsertionSort {
    public static void main (String[] args){
        int insertion[] = {5,6,2,3,1,8,4};

        for(int i=1;i<insertion.length;i++){
            int key = insertion[i];
            int j = i-1;

            while(j>=0 && insertion[j] >key){
                insertion[j+1] = insertion[j];
                j--;
            }
            insertion[j+1] = key;

        }

        for (int num : insertion){
            System.out.print(num+ " ");
        }
    }
}
