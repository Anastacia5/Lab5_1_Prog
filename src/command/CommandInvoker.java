package command;

import java.util.Map;
import java.util.Scanner;
import collection.CollectionManager;
import util.InputHelper;
import java.util.LinkedHashMap;

/**
 * Инвокер команд. Хранит зарегистрированные команды и выполняет их по имени.
 * Реализует паттерн "Команда" для разделения запроса и выполнения.
 * @author Ваше имя
 * @version 1.0
 */
public class CommandInvoker {
    /** Хранилище зарегистрированных команд (сохраняет порядок регистрации) */
    private final Map<String, Command> commands = new LinkedHashMap<>();
    /**
     * Регистрирует команду под указанным именем.
     * @param name имя команды (например, "help", "insert")
     * @param command объект команды
     */
    public void register (String name, Command command){
        commands.put(name, command);
    }
    /**
     * Выполняет команду на основе строки ввода.
     * Разбирает строку, выделяет имя команды и аргументы,находит соответствующую команду и выполняет её.
     * @param input строка ввода (например, "insert key1")
     * @param scanner сканер для текущего источника ввода
     * @param manager менеджер коллекции
     * @param helper помощник ввода, связанный с тем же сканером
     */
    public void executeCommand(String input, Scanner scanner, CollectionManager manager, InputHelper helper) {
        String[] parts = input.trim().split("\\s+", 2);
        String commandName = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1] : null;

        Command cmd = commands.get(commandName);
        if (cmd == null) {
            System.out.println("Неизвестная команда. Введите 'help' для справки. ");
            return;
        }
        try {
            cmd.execute(args, scanner, manager, helper);
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении команды: " + e.getMessage());
        }
    }
    /**
     * Возвращает карту всех зарегистрированных команд.
     * Используется командой help для вывода списка.
     * @return Map имён команд и их объектов
     */
    public Map<String, Command> getCommands() {
        return commands;
    }
}
