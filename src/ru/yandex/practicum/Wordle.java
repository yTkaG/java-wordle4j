package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.Scanner;

public class Wordle {
    private static final String DICTIONARY_FILE = "words_ru.txt";
    private static final String LOG_FILE = "wordle.log";

    public static void main(String[] args) {
        try (PrintWriter log = new PrintWriter(LOG_FILE, "UTF-8");
             Scanner scanner = new Scanner(System.in)) {

            try {
                WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
                WordleDictionary dictionary = loader.load(DICTIONARY_FILE);
                WordleGame game = new WordleGame(dictionary, log);

                System.out.println("Угадайте существительное из пяти букв за 6 попыток");
                System.out.println("Для подсказки введите пустую строку (подсказка не расходует попытку)");

                while (!game.isFinished()) {

                    if (!scanner.hasNextLine()) {
                        break;
                    }

                    String input = scanner.nextLine();

                    try {
                        String result = game.makeGuess(input);

                        if (input.trim().isEmpty()) {
                            System.out.println("Подсказка: " + result);
                        } else {
                            System.out.println(result);

                            if (!game.isFinished()) {
                                System.out.println("Осталось попыток: " + game.getStepsLeft());
                            }
                        }
                    } catch (IllegalArgumentException | IllegalStateException | WordNotFoundInDictionary e) {
                        System.out.println(e.getMessage());
                    }
                }

                if (game.isWon()) {
                    System.out.println("Вы угадали! Загаданное слово: " + game.getAnswer());
                } else {
                    System.out.println("Игра окончена. Загаданное слово: " + game.getAnswer());
                }

            } catch (Exception e) {
                log.println("Критическая ошибка: " + e);
                e.printStackTrace(log);
                log.close();

                System.out.println("Не удалось запустить игру. " + "Подробности записаны в " + LOG_FILE);
            }

        } catch (Exception e) {
            System.out.println("Не удалось создать или закрыть лог-файл: " + e.getMessage());
        }
    }
}