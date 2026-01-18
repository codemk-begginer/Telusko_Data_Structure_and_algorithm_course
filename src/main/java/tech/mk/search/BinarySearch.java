package tech.mk.search;

public class BinarySearch {
    public static void main(String... args){

        int numms[]={5,6,2,3,1,8,4};
        int target = 4;

        int result= binarySearch( numms, target,0,numms.length-1);

        if(result!= -1){
            System.out.println("element found at index: " + result);
        }else{
        System.out.println("element not found");
        }

    }

    public static int binarySearch(int[] numms, int target, int left ,int right) {
        //5'7'9'11'13
        int steps = 0;
//        int left = 0;
//        int right = numms.length - 1;

        if (left <= right) {
            int mid = (left + right) / 2;

            if (numms[mid] == target)
                return mid;
            else if (numms[mid] < target)
                return binarySearch(numms, target, mid + 1, right);
            else
                return binarySearch(numms, target, left, mid - 1);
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
