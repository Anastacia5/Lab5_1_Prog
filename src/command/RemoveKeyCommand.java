package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Scanner;

public class RemoveKeyCommand implements Command{
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()){
            throw new IllegalArgumentException("Не указан ключю Использование: remove_key <ключ>");
        }
        String key = args.trim();
        manager.removeKey(key);
        System.out.println("Элемент с ключом '"+ key+ "' удален");
    }
    @Override
    public String getDescription() {
        return "remove_key null : удалить элемент по ключу";
    }
}
