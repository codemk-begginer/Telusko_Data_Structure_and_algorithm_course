package tech.mk.Queu;

public class Runner {
    public static void main (String... args){

        Queu queu = new Queu();

//        queu.enqueue(5);
//        queu.enqueue(2);
        queu.enqueue(7);
        queu.enqueue(3);

//        queu.deQueue();
//        queu.deQueue();

        queu.enqueue(9);
        queu.enqueue(1);

//        System.out.println("size "+ queu.size);

        System.out.println(queu.isFull());
        queu.show();


    }
}
