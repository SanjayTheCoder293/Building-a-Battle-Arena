package com.Inheritance1part;


//Level 1: Foundation
class Character {
 protected String name;
 protected int health;
 protected int attackPower;

 // Level 2: Constructor
 public Character(String name, int health, int attackPower) {
     this.name = name;
     this.health = health;
     this.attackPower = attackPower;
 }

 // Level 3: Logic & Behavior
 public void takeDamage(int damage) {
     this.health -= damage;
     System.out.println(name + " takes " + damage + " damage! Health left: " + health);
 }

 public boolean isAlive() {
     return health > 0;
 }

 // This will be overridden by children
 public void performAction(Character opponent) {
     System.out.println(name + " stands ready.");
 }
}

//Warrior: High health, basic strike
class Warrior extends Character {
 public Warrior(String name) {
     // Level 2: super() calls Parent(name, health, attackPower)
     super(name, 150, 15); 
 }

 @Override
 public void performAction(Character opponent) {
     System.out.println(name + " swings a heavy axe at " + opponent.name + "!");
     opponent.takeDamage(this.attackPower);
 }
}

//Mage: Lower health, but double damage "Spell"
class Mage extends Character {
 private int mana = 2; // Unique to Mage

 public Mage(String name) {
     super(name, 80, 25); 
 }

 @Override
 public void performAction(Character opponent) {
     if (mana > 0) {
         System.out.println(name + " casts a Lightning Bolt on " + opponent.name + "!");
         opponent.takeDamage(this.attackPower * 2); // Double damage spell
         mana--;
     } else {
         System.out.print(name + " is out of mana! ");
         super.performAction(opponent); // Level 2: super. calls parent's basic logic
         opponent.takeDamage(this.attackPower / 2);
     }
 }
}

public class VideoGameDevelopment {

    public static void main(String[] args) {
        Character player1 = new Warrior("Thorin");
        Character player2 = new Mage("Gandalf");

        System.out.println("--- BATTLE START ---");

        // Simple Game Loop
        while (player1.isAlive() && player2.isAlive()) {
            player1.performAction(player2);
            if (player2.isAlive()) {
                player2.performAction(player1);
            }
            System.out.println("--------------------");
        }

        // Win Logic
        if (player1.isAlive()) {
            System.out.println("WINNER: " + player1.name);
        } else {
            System.out.println("WINNER: " + player2.name);
        }
    }
}














