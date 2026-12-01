package Study_Brod.adts;

public class QueuePractice {
    static void main(String[] args) {
        StringQueue roulette = new StringQueue();

        roulette.enqueue("Donald");
        roulette.enqueue("Vladimir P");
        roulette.enqueue("Vladimir Z");
        roulette.enqueue("Emanuel");
        roulette.enqueue("Alexandr");
        roulette.enqueue("Petr");

        String onTurn;
        while (roulette.getSize()>1){
            onTurn = roulette.dequeue();

            if (Math.random()>0.16666666667){
                roulette.enqueue(onTurn);
                System.out.println(onTurn+" alive");
            }
            else {
                System.out.println(onTurn+" died");
            }
        }
        System.out.println("Winer: "+roulette.first.data);

    }
}
