import characters.Archbishop;
import characters.Eliza;
import characters.King;
import environment.SaintStatue;
import environment.SecretRoom;
import exceptions.IllegalActionException;
import exceptions.LostTemperException;
import java.util.Random;

public class Simulation {
        public static void main(String[] args) {
            System.out.println("========== НАЧАЛО СЦЕНАРИЯ ==========");
            Random random = new Random();

            // 1. СОЗДАНИЕ ПЕРСОНАЖЕЙ И ПРЕДМЕТОВ
            SecretRoom room = new SecretRoom("Потайная комнатка", true);
            King king = new King("Король");
            Archbishop archbishop = new Archbishop("Архиепископ");
            Eliza eliza = new Eliza("Элиза", room);

            // Добавляем статуи святых королю (или в зал, где они стоят)
            king.addStatue(new SaintStatue("мрамора"));
            king.addStatue(new SaintStatue("золота"));

            // 2. ВАРИАТИВНОСТЬ: Начальное состояние
            int initialDoubt = 10 + random.nextInt(41); // от 10 до 50
            System.out.println("\nИнициализация: Начальный уровень сомнения Короля: " + initialDoubt);

            // Устанавливаем начальное количество рубашек (от 1 до 11)
            int shirts = 1 + random.nextInt(11);
            eliza.setShirtsLeft(shirts);
            System.out.println("Инициализация Элизе осталось сшить рубашек: " + shirts);

            // 3. РАЗВИТИЕ СЮЖЕТА (ДЕНЬ)
            // Архиепископ доносит королю
            archbishop.reportToKing(king);
            king.doubt(eliza);

            // ВАРИАТИВНОСТЬ: Поведение статуй
            System.out.println("\nСобытие: Святые статуи в зале...");
            boolean statuesShake = random.nextBoolean(); // 50/50

            if (statuesShake && !king.getStatues().isEmpty()) {
                for (SaintStatue statue : king.getStatues()) {
                    statue.shakeHead(); // Используем полиморфизм через интерфейс
                }
                archbishop.misinterpret(king.getStatues().get(0));
                king.doubt(eliza); // Сомнение растет
            } else {
                System.out.println("  *Статуи святых неподвижны*");
                System.out.println("  (Архиепископ не может использовать это как аргумент)");
            }

            // Король плачет
            king.cry();

            // 4. РАЗВИТИЕ СЮЖЕТА (НОЧЬ)
            king.setPretendingToSleep(true);

            try {
                king.spyOn(eliza);
                eliza.workSecretly();

                // ВАРИАТИВНОСТЬ: Реакция Элизы
                if (eliza.getShirtsLeft() > 1) {
                    System.out.println("\nСобытие: Король видит, что Элиза исчезла в потайной комнатке.");
                    System.out.println("  Лицо Короля становилось все мрачнее и мрачнее...");
                    eliza.beSad();
                } else {
                    System.out.println("\nСобытие: Король видит, что Элиза в отчаянии.");
                    System.out.println("  Ей не хватает всего одной рубашки!");
                    throw new LostTemperException("Элиза не успевает закончить работу, эмоции накаляются!");
                }

            } catch (IllegalActionException e) {
                // Обработка unchecked исключения
                System.out.println("\n!!! ОШИБКА: " + e.getMessage());
            } catch (LostTemperException e) {
                // Обработка checked исключения
                System.out.println("\n!!! КРИТИЧЕСКИЙ МОМЕНТ: " + e.getMessage());
            } finally {
                System.out.println("\n[Блок finally] Ночь заканчивается, наступает утро.");
            }

            // 5. РАЗВЯЗКА
            System.out.println("\nСобытие: Архиепископ приходит к Элизе и просит ее уйти.");
            System.out.println("  Элиза знает, что она невинна, и продолжает работать.");
            eliza.act(); // Вызов абстрактного метода (полиморфизм)

            System.out.println("\n========== КОНЕЦ СЦЕНАРИЯ ==========");
            System.out.println("Итоговое состояние Короля: " + king.toString());
            System.out.println("Итоговое состояние Элизы: " + eliza.toString());
        }
    }
