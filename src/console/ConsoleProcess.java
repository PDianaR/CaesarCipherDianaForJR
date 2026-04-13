package console;

import exception.AlphabetsException;
import exception.FileProcessorException;
import service.CaesarService;

import java.util.Scanner;

public class ConsoleProcess {

        private final CaesarService caesarService;
        private final Scanner scanner;

        public ConsoleProcess() {
            this.caesarService = new CaesarService();
            this.scanner = new Scanner(System.in);
        }

        public void start() {
            System.out.println("=== Добро пожаловать в программу шифрования Цезаря ===");
            System.out.println("Программа работает с русским алфавитом и знаками препинания\n");

            boolean running = true;

            while (running) {
                printMenu();
                int choice = getIntInput("Выберите опцию: ");

                switch (choice) {
                    case 1:
                        printEncrypt();
                        break;
                    case 2:
                        printDecrypt();
                        break;
                    case 3:
                        System.out.println("До свидания!");
                        running = false;
                        break;
                    default:
                        System.out.println("Ошибка: Неверный выбор. Пожалуйста, выберите 1, 2 или 3.\n");
                }
            }

            scanner.close();
        }

        private void printMenu() {
            System.out.println("=== МЕНЮ ===");
            System.out.println("1. Зашифровать файл");
            System.out.println("2. Расшифровать файл");
            System.out.println("3. Выход");
        }

        private void printEncrypt() {
            System.out.println("\n--- Шифрование файла ---");

            String inputFile = getStringInput("Введите путь к файлу для чтения: ");
            String outputFile = getStringInput("Введите путь для сохранения зашифрованного файла: ");
            int key = getIntInput("Введите ключ шифрования (целое число): ");

            System.out.println("\nНачинаю шифрование...");

            try {
                caesarService.encrypt(inputFile, outputFile, key, false);
                System.out.println("✓ Шифрование успешно завершено!");
                System.out.println("Зашифрованный файл сохранен по пути: " + outputFile + "\n");
            } catch (FileProcessorException ex) {
                System.err.println("✗ Ошибка при шифровании: " + ex.getMessage());
                if (ex.getCause() != null) {
                    System.err.println("Причина: " + ex.getCause().getMessage());
                }
                System.out.println();
            } catch (AlphabetsException ex) {
                System.err.println("✗ Ошибка алфавита: " + ex.getMessage() + "\n");
            } catch (Exception ex) {
                System.err.println("✗ Непредвиденная ошибка: " + ex.getMessage() + "\n");
            }
        }

        private void printDecrypt() {
            System.out.println("\n--- Расшифрование файла ---");

            String inputFile = getStringInput("Введите путь к зашифрованному файлу: ");
            String outputFile = getStringInput("Введите путь для сохранения расшифрованного файла: ");
            int key = getIntInput("Введите ключ расшифрования (целое число): ");

            System.out.println("\nНачинаю расшифрование...");

            try {
                caesarService.decrypt(inputFile, outputFile, key, true);
                System.out.println("✓ Расшифрование успешно завершено!");
                System.out.println("Расшифрованный файл сохранен по пути: " + outputFile + "\n");
            } catch (FileProcessorException ex) {
                System.err.println("✗ Ошибка при расшифровании: " + ex.getMessage());
                if (ex.getCause() != null) {
                    System.err.println("Причина: " + ex.getCause().getMessage());
                }
                System.out.println();
            } catch (AlphabetsException ex) {
                System.err.println("✗ Ошибка алфавита: " + ex.getMessage() + "\n");
            } catch (Exception ex) {
                System.err.println("✗ Непредвиденная ошибка: " + ex.getMessage() + "\n");
            }
        }

        private String getStringInput(String prompt) {
            System.out.print(prompt);
            return scanner.nextLine().trim();
        }

        private int getIntInput(String prompt) {
            while (true) {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException ex) {
                    System.out.println("Ошибка: Пожалуйста, введите целое число.");
                }
            }
        }
    }

