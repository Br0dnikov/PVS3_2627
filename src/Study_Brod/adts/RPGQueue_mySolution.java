package Study_Brod.adts;

import java.util.LinkedList;
import java.util.Queue;

class Character {
    String name;
    int health;
    int attack;

    public Character(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    /**
     * Postava se pokusi zautocit na jinou
     *
     * @param opponent postava, na kterou je utoceno
     */
    public void attack(Character opponent) {
        opponent.health -= this.attack;
    }

    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public String toString() {
        return name + " (HP: " + health + ", Attack: " + attack + ")";
    }
}

public class RPGQueue_mySolution {
    public static void main(String[] args) {
        Queue<Character> team1 = new LinkedList<>();
        Queue<Character> team2 = new LinkedList<>();

        team1.add(new Character("Warrior", 50, 10));
        team1.add(new Character("Mage", 30, 15));
        team1.add(new Character("Rogue", 40, 12));

        team2.add(new Character("Goofy Bear", 55, 8));
        team2.add(new Character("Spider", 15, 14));
        team2.add(new Character("AnotherSpider", 15, 14));
        team2.add(new Character("Wolf", 45, 10));

        System.out.println("Starting Battle!");
        System.out.println("Team 1: " + team1);
        System.out.println("Team 2: " + team2);

        //dokud v obou tymech nekdo jo, bojuje se, nez jeden tym je prazdny
        while (!team1.isEmpty() && !team2.isEmpty()) {
            //Smycka souboje
            Character CurrentPlayerTeam1 = team1.poll();
            Character CurrentPlayerTeam2 = team2.poll();

            while(CurrentPlayerTeam1.health>0 && CurrentPlayerTeam2.health>0){
                CurrentPlayerTeam1.attack(CurrentPlayerTeam2);
                CurrentPlayerTeam2.attack(CurrentPlayerTeam1);
            }

            if (CurrentPlayerTeam1.isAlive()){
                team1.add(CurrentPlayerTeam1);
            }

            else team2.add(CurrentPlayerTeam2);

            System.out.println("Team 1: " + team1);
            System.out.println("Team 2: " + team2);
            System.out.println("-----------------------------------");
        }

        //kdo vyhral? 
        if (team1.isEmpty()) {
            System.out.println("Team 2 wins the battle!");
        }
        else System.out.println("Team 1 wins the battle!");

    }
}
