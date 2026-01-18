package tech.mk.Stack;

public class Runner {
    public static void main(String... args){
        Stack nums = new Stack();
        nums.push(15);
        nums.push(8);
        nums.push(10);
        nums.push(7);
        nums.push(9);



       // System.out.println(nums.peek());

        //System.out.println(nums.pop());
        System.out.println("the size is  "+nums.size());
        nums.show();

        System.out.println("Empty = "+ nums.isEmpty());


    }
}
