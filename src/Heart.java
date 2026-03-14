import java.util.Random;
import java.util.Scanner;

import java.util.Random;
import java.util.Scanner;

public class Heart {
    private String image = "\u2764\uFE0F"; // UTF символ сердечка ❤️
    private final int x, y;
    private boolean isActive = true;
    Random r = new Random();

    Heart(int sizeBoard) {
        // Размещаем сердечко на игровом поле, но не на первой строке (где замок)
        this.y = r.nextInt(sizeBoard - 1) + 1; // от 1 до sizeBoard-1
        this.x = r.nextInt(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public boolean isActive() {
        return isActive;
    }

    public void deactivate() {
        isActive = false;
    }

    public boolean conflictPerson(int perX, int perY) {
        return perY - 1 == this.y && perX - 1 == this.x && isActive;
    }

    // Задание для получения сердечка
    public boolean taskHeart(int difficultGame) {
        System.out.println("❤️ Вы нашли сердечко! Чтобы получить +1 жизнь, выполните задание: ❤️");
        int x = 0, y = 0, a = 0, b = 0, m = 0, n = 0;
        if (difficultGame == 1) {
            return taskHeartEasy();
        } else {
            // Генерируем задание в зависимости от сложности
            int taskType = r.nextInt(3); // 0, 1 или 2 - разные типы заданий

            switch (taskType) {
                case 0: // Математическая задача
                    x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                    y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                    int trueAnswer = x + y;
                    System.out.println("Реши пример: " + x + " + " + y + " = ?");
                    break;

                case 1: // Задача на умножение
                    a = r.nextInt(5 * (difficultGame - 1), 5 * difficultGame);
                    b = r.nextInt(5 * (difficultGame - 1), 5 * difficultGame);
                    int multAnswer = a * b;
                    System.out.println("Сколько будет: " + a + " × " + b + " = ?");
                    break;

                case 2: // Задача на вычитание
                    m = r.nextInt(20 * (difficultGame - 1), 20 * difficultGame);
                    n = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                    int subAnswer = m - n;
                    System.out.println("Реши пример: " + m + " - " + n + " = ?");
                    break;

                default:
                    return taskHeartEasy();
            }

            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();

            // Проверяем правильность ответа в зависимости от типа задания
            boolean isCorrect = false;
            switch (taskType) {
                case 0:
                    isCorrect = (ans == x + y);
                    break;
                case 1:
                    isCorrect = (ans == a * b);
                    break;
                case 2:
                    isCorrect = (ans == m - n);
                    break;
            }

            if (isCorrect) {
                System.out.println("Верно! ❤️ Ты получил дополнительную жизнь!");
                return true;
            } else {
                System.out.println("Неправильно! Сердечко исчезает без награды...");
                return false;
            }
        }
    }

    // Легкое задание для 1 уровня сложности
    public boolean taskHeartEasy() {
        System.out.println("Отгадай число от 1 до 5:");
        int secretNumber = r.nextInt(5) + 1;
        Scanner sc = new Scanner(System.in);
        int ans = sc.nextInt();

        if (ans == secretNumber) {
            System.out.println("Угадал! ❤️ Получай жизнь!");
            return true;
        } else {
            System.out.println("Не угадал... Загаданное число было: " + secretNumber);
            return false;
        }
    }
}