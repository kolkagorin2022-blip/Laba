package characters;

import enums.Mood;
import environment.SaintStatue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Archbishop  extends Character {
    private final List<String> evilWords;

    public Archbishop(String name) {
        super(name);
        this.evilWords = new ArrayList<>();
        this.evilWords.add("Она невинна лишь на вид!");
        this.evilWords.add("Святые свидетельствуют против нее!");
        this.evilWords.add("Это колдовство!");
    }

    public void reportToKing(King k) {
        System.out.println("\nСобытие: " + this.name + " пришел к " + k.getName() + " с докладом.");
        this.mood = Mood.ANGRY;

        // Вывод злых слов (случайное количество)
        Random rand = new Random();
        int wordsToSay = 1 + rand.nextInt(evilWords.size());
        System.out.print("  " + this.name + " говорит: ");
        for (int i = 0; i < wordsToSay; i++) {
            System.out.print("\"" + evilWords.get(i) + "\" ");
        }
        System.out.println();

        k.listenToArchbishop(this);
    }

    public void misinterpret(SaintStatue statue) {
        System.out.println("  " + this.name + " перетолковывает качание головы статуи по-своему:");
        System.out.println("  \"Святые свидетельствуют против нее, неодобрительно качая головами!\"");
    }

    @Override
    public void act() {
        System.out.println(this.name + " действует по сюжету.");
    }
}

