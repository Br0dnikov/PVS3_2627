package Study_Brod.adts;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePractice {

    static void DramaticPouse(int n){
        try {
            Thread.sleep(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static void main(String[] args) {
//        StringQueue roulette = new StringQueue();
//
//        roulette.enqueue("Donald");
//        roulette.enqueue("Vladimir P");
//        roulette.enqueue("Vladimir Z");
//        roulette.enqueue("Emanuel");
//        roulette.enqueue("Alexandr");
//        roulette.enqueue("Petr");
//
//        String onTurn;
//        while (roulette.getSize()>1){
//            onTurn = roulette.dequeue();
//            System.out.println("Aiming at "+onTurn);
//            DramaticPouse(500);
//
//            if (Math.random()>0.16666666667){
//                roulette.enqueue(onTurn);
//                System.out.println(onTurn+" alive");
//            }
//            else {
//                System.out.println(onTurn+" died");
//            }
//        }
//        System.out.println("Winer: "+roulette.first.data);
        LinkedList<Player> players = new LinkedList<>();

        players.add(new Player("Churka"));
        players.add(new Player("Churka1"));
        players.add(new Player("Churka2"));
        players.add(new Player("Churka3"));
        players.add(new Player("Churka4"));

        Queue<Player> playerQueue = players;
        Player current;
        while (players.size()>1){
            current = playerQueue.poll();
            System.out.println("Currently playing: "+current.name);
            DramaticPouse(500);

            if (Math.random()>0.166){
                System.out.println(current.name+" is alive");
                playerQueue.offer(current);
            }
            else {
                System.out.println(current.name+" is died");
            }
        }
        System.out.println("Winner is: "+playerQueue.poll().name);
    }
}

class Player{
    String name;
    int score;

    public Player(String name){
        this.name = name;
        this.score = 0;
    }

    void increaseScore(int toAdd){
        score += toAdd;
    }
}
