package tech.mk.sort;

public class SelectionSort {
    public static void main(String[] args){
        int selection[]={6,5,2,8,9,4};
        int selectionSize = selection.length;
        int selectionTemp =0;
        int minIndex = -1;

        System.out.println("before sorting");
        for (int bub:selection ){
            System.out.print(bub+ " ");
        }
        System.out.println();

        for (int i=0;i<selectionSize-1;i++){

            minIndex=i;
            for (int j=i+1;j<selectionSize;j++){
                if(selection[minIndex]>selection[j]){
                    minIndex = j;
                }
            }

            selectionTemp = selection[minIndex];
            selection[minIndex] = selection[i];
            selection[i]=selectionTemp;

            for (int sel:selection ){
                System.out.print(sel +" ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("after sorting");
        for (int sel:selection ){
            System.out.print(sel +" ");
        }
    }
}
