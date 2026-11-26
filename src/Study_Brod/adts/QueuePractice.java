package Study_Brod.adts;

public class QueuePractice {
    static void main(String[] args) {
        StringQueue roulette = new StringQueue();

        roulette.enqueue("Donald");
        roulette.enqueue("Vladimir");
        roulette.enqueue("Vladimir");
        roulette.enqueue("Emanuel");
        roulette.enqueue("Alexandr");
        roulette.enqueue("Petr");

        String onTurn;
        while (roulette.getSize()>0){
            onTurn = roulette.dequeue();

            if (Math.random()>0.16666666667){
                roulette.enqueue(onTurn);
            }
        }
    }
}
