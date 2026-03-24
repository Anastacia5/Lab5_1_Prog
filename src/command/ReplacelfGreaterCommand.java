package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;
import model.SpaceMarine;
public class ReplacelfGreaterCommand implements Command{
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()) {
            throw new IllegalArgumentException("Не указан ключ. Использование: replace_if_greater null {element}");
        }
        String key = args.trim();
        SpaceMarine newMarine = helper.readSpaceMarine();
        boolean replaced = manager.replaceIfGreater(key, newMarine);
        if (replaced) {
            System.out.println("Значение по ключу '" + key + "' заменено (новое больше старого по health).");
        } else {
            System.out.println("Замена не произведена: новое значение не больше старого.");
        }
    }
    @Override
    public String getDescription(){
        return "replace_if_greater null {element} : заменить по ключу, если новое значение больше";
    }
}
