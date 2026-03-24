package command;

import java.util.Map;
import java.util.Scanner;
import collection.CollectionManager;
import util.InputHelper;
import java.util.LinkedHashMap;

public class CommandInvoker {
    private final Map<String, Command> commands = new LinkedHashMap<>();

    public void register (String name, Command command){
        commands.put(name, command);
    }
    public void executeCommand(String input, Scanner scanner, CollectionManager manager, InputHelper helper) {
        String[] parts = input.trim().split("\\s+", 2);
        String commandName = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1] : null;

        Command cmd = commands.get(commandName);
        if (cmd == null) {
            System.out.println("Неизвестная команда. Введите 'help' для справки.");
            return;
        }
        try {
            cmd.execute(args, scanner, manager, helper);
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении команды: " + e.getMessage());
        }
    }
    //возвращает карту команд (для help)
    public Map<String, Command> getCommands() {
        return commands;
    }
}
