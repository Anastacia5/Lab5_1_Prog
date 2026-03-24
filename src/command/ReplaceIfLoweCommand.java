package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;
import java.util.Scanner;

public class ReplaceIfLoweCommand implements Command {
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper) {
        if (args == null || args.trim().isEmpty()) {
            throw new IllegalArgumentException("Не указан ключ. Использование: replace_if_lowe null {element}");
        }
        String key = args.trim();
        SpaceMarine newMarine = helper.readSpaceMarine();
        boolean replaced = manager.replaceIfLowe(key, newMarine);
        if (replaced) {
            System.out.println("Значение по ключу '" + key + "' заменено (новое меньше старого по health).");
        } else {
            System.out.println("Замена не произведена: новое значение не меньше старого.");
        }
    }

    @Override
    public String getDescription() {
        return "replace_if_lowe null {element} : заменить по ключу, если новое значение меньше (по health)";
    }
}