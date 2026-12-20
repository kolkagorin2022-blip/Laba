package characters;

import enums.Mood;
import environment.SecretRoom;

public class Eliza extends Character {
    private int shirtsLeft;
    private final boolean isInnocent;
    private SecretRoom secretRoom;

    public Eliza(String name, SecretRoom room) {
        super(name);
        this.shirtsLeft = 11; // По умолчанию, может меняться
        this.isInnocent = true;
        this.secretRoom = room;
    }

    public void workSecretly() {
        if (shirtsLeft > 0) {
            shirtsLeft--;
            System.out.println("\nСобытие: " + this.name + " ушла в " + secretRoom.name() + " и шьет рубашку.");
            System.out.println("  Осталось связать рубашек: " + shirtsLeft);
        } else {
            System.out.println("\nСобытие: " + this.name + " закончила работу!");
        }
    }

    public void beSad() {
        this.mood = Mood.SAD;
        System.out.println("  *Сердце " + this.name + " ныло от страха и от жалости к братьям*");
        System.out.println("  *На королевский пурпур катились горькие слезы*");
    }

    public int getShirtsLeft() { return shirtsLeft; }
    public void setShirtsLeft(int shirtsLeft) { this.shirtsLeft = shirtsLeft; }

    @Override
    public void act() {
        System.out.println(this.name + " действует по сюжету.");
    }
    public boolean isInnocent(){
        return isInnocent;
    }
}

