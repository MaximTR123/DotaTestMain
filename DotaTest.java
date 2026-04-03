package DotaTest;

import java.lang.reflect.Array;
import java.util.Scanner;
import java.util.ArrayList;

class Hero {
    private int ID;
    private String name;
    private double health;
    private double mana;
    private int armor;
    private double damage;
    private int flask = 200;
    private int mango = 70;

    //ID
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    //Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //Health
    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    //Mana
    public double getMana() {
        return mana;
    }

    public void setMana(double mana) {
        this.mana = mana;
    }

    //Armor
    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    //Damage
    public double getDamage() {
        return damage;
    }

    public void setDamage(double damage) {
        this.damage = damage;
    }

    //Flask
    public int getFlask() {
        return flask;
    }

    //Mango
    public int getMango() {
        return mango;
    }

    //Healing methods
    public void useFlask() {
        this.health += flask;
        System.out.println("Hero " + this.name + " healed by flask and has " + this.health + "HP.");
    }

    public void useMango() {
        this.mana += mango;
        System.out.println("Hero " + this.name + " restored mana by mango and has " + this.mana + " mana pool.");
    }

    //info method
    public void info(Hero target) {
        System.out.println("Hero: " + target.getName() + " with ID: " + target.getID() + "\nHas " + target.getHealth() + "HP\n" + target.getMana() + " mana pool\n" +  target.getArmor() + " armor\n" + target.getDamage() + " damage\n" + "________________________________________________");
    }

    //Attack method
    public void attack(Hero target) {
        double finalDamage = this.getDamage() - target.getArmor();

        if(finalDamage < 0) finalDamage = 0;

        target.setHealth(target.getHealth() - finalDamage);

        System.out.println("Hero: " + this.getName() + " attacks " + target.getName() + " for " + finalDamage + " damage!");
    }

    //Greeting method
    public void greeting(Hero target) {
        System.out.println("Hi, i'm " + target.getName());
    }
}

class ShadowFiend extends Hero {
    public ShadowFiend() {
        setID(1);
        setName("Shadow Fiend");
        setHealth(1000);
        setMana(500);
        setArmor(5);
        setDamage(77);
    }
}

class Pudge extends Hero {
    public Pudge() {
        setID(2);
        setName("Pudge");
        setHealth(1200);
        setMana(400);
        setArmor(4);
        setDamage(70);
    }
}

public class DotaTest {
    public static void main(String[] args) {
        ShadowFiend shadowFiend = new ShadowFiend();
        Pudge pudge = new Pudge();
        Hero hero = new Hero();
        Scanner sc = new Scanner(System.in);
        ArrayList<Hero> heroes = new ArrayList<>();

        heroes.add(shadowFiend);
        heroes.add(pudge);

        int count = 0;
        while (true) {
            System.out.println("Welcome to Dota Console Game\nPlease choose one option from menu");
            //menu greeting
            System.out.println("1.Choose Hero." + "\n2.Rooles." + "\n3.Exit");
            int answer = sc.nextInt();
            switch (answer) {
                case 1:
                    for (Hero h : heroes) {
                        System.out.println("Choose hero by writing an ID");
                        h.info(h);
                    }
                    int heroNumber = sc.nextInt();

                    switch (heroNumber) {
                        case 1:
                            hero.greeting(shadowFiend);
                            break;
                        case 2:
                            hero.greeting(pudge);
                            break;
                        default:
                            System.out.println("Wrong ID!");
                            break;
                    }
                    break;
                case 2:
                    System.out.println("Some rooles." + "\n_________________________");
                    break;
                case 3:
                    return;
                default:
                    System.err.println("Error" + System.err);
            }
        }
    }
}

