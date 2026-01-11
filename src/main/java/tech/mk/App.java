package tech.mk;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ///Sorting

        /// Bubble sort
        int bubble[]={6,5,2,8,9,4};
        int size = bubble.length;
        int temp =0;

//        System.out.println("before sorting");
//        for (int bub:bubble ){
//            System.out.print(bub+ " ");
//        }

        for (int i=0;i<size;i++){
            for (int j=0;j<size-i-1;j++){
                if (bubble[j] > bubble[j+1])
                {
                  temp = bubble[j];
                  bubble[j] = bubble[j+1];
                  bubble[j+1]=temp;
                }
            }

//             System.out.println();
//            System.out.println("****************");
//            for (int bub:bubble ){
//                System.out.print(bub +" ");
//            }
        }

//        System.out.println();
//        System.out.println("after sorting");
//        for (int bub:bubble ){
//            System.out.print(bub +" ");
//        }

        /// Selection sort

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




        /// Binary and linear search


        int numms[]= new int[1000];
        int target = 900;

        int result1= binarySearch( numms, target,0,numms.length-1);
        int result2= linearSearch(numms, target);

        if(result1!= -1){
        System.out.println("element found at index: " + result1);
        }else{
//        System.out.println("element not found");
          }


     }

    public static int linearSearch(int[] numms, int target) {
        int steps = 0;
        for (int i=0; i < numms.length; i++) {
            steps ++;
            if (numms[i] == target) {
//                System.out.println("steps taken by linear :" +steps);
                return i;
            }
        }
//        System.out.println("steps taken by linear :" +steps);
        return -1;
    }

    public static int binarySearch(int[] numms, int target, int left ,int right) {
        //5'7'9'11'13
        int steps = 0;
//        int left = 0;
//        int right = numms.length - 1;

        if (left<=right){
            int mid = (left+right)/2;

            if(numms[mid]== target)
                return mid;
            else if(numms[mid]< target)
               return binarySearch(numms,target,mid+1,right);
            else
                return binarySearch(numms,target,left,mid-1);
        }

//        while(left<=right){
//            steps ++;
//            int mid = (left+right)/2;
//            if(numms[mid]== target){
//                System.out.println("steps taken by Binary :" +steps);
//                return mid;
//            }else if(numms[mid]< target){
//                left = mid + 1;
//            }else
//                right = mid -1;
//
//        }
//        System.out.println("steps taken by Binary :" +steps);
        return -1;



    }



}
