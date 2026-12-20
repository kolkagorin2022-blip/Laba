package characters;

import enums.Mood;
import environment.SaintStatue;
import exceptions.IllegalActionException;

import java.util.ArrayList;
import java.util.List;

public class King  extends Character {
    private int doubtLevel;
    private boolean isPretendingToSleep;
    private int tears;
    private List<SaintStatue> statues;

    public King(String name) {
        super(name);
        this.doubtLevel = 0;
        this.isPretendingToSleep = false;
        this.tears = 0;
        this.statues = new ArrayList<>();
    }

    public void addStatue(SaintStatue statue) {
        statues.add(statue);
    }

    public List<SaintStatue> getStatues() {
        return statues;
    }

    public void listenToArchbishop(Archbishop a) {
        System.out.println("\nСобытие: " + this.name + " слушает " + a.getName() + ".");
        this.mood = Mood.DOUBTFUL;
        this.isSuspicious = true;
    }

    public void cry() {
        this.tears += 2;
        System.out.println("  *Две крупные слезы покатились по щекам " + this.name + "*");
        System.out.println("  Сомнение и отчаяние овладели его сердцем.");
    }

    public void spyOn(Eliza e) {
        if (!isPretendingToSleep) {
            throw new IllegalActionException("Король не может шпионить, если он не притворяется спящим!");
        }
        System.out.println("\nСобытие: " + this.name + " ночью притворился спящим и следит за " + e.getName() + ".");
        this.mood = Mood.DESPERATE;
        this.doubtLevel += 20;
    }

    public void doubt(Eliza e) {
        this.doubtLevel += 30;
        System.out.println("  *Уровень сомнения " + this.name + " повысился до " + this.doubtLevel + "*");
    }

    public void setPretendingToSleep(boolean pretending) {
        this.isPretendingToSleep = pretending;
    }

    @Override
    public void act() {
        System.out.println(this.name + " действует по сюжету.");
    }
}

