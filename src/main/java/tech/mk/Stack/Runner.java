package tech.mk.Stack;

public class Runner {
    public static void main(String... args){
        DynamicStack nums = new DynamicStack();
        nums.push(15);
        nums.show();
        nums.push(8);
        nums.show();
        nums.push(10);
        nums.show();
        nums.push(7);
        nums.show();
        nums.push(9);
        nums.show();

        nums.pop();
        nums.show();

        nums.pop();
        nums.show();

        nums.pop();
        nums.show();

        nums.pop();
        nums.show();



       // System.out.println(nums.peek());

        //System.out.println(nums.pop());
//        System.out.println("the size is  "+nums.size());
//        nums.show();
//
//        System.out.println("Empty = "+ nums.isEmpty());


    }
}
