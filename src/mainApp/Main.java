package mainApp;

import console.ConsoleProcess;

public class Main {
    public static void main(String[] args) {
        ConsoleProcess consoleProcess = new ConsoleProcess();
        try {
            consoleProcess.start();
        } catch (Exception ex) {
            System.err.println("Критическая ошибка приложения: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}