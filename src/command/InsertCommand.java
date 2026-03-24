package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;
import java.util.Scanner;

public class InsertCommand implements Command{
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()){
            throw new IllegalArgumentException("Не указан ключю Использование: insert <ключ>");
        }
        String key = args.trim();
        if (manager.getCollection().containsKey(key)){
            throw new IllegalArgumentException("Ключ '"+key+ "' уже существует");
        }
        SpaceMarine marine = helper.readSpaceMarine();
        manager.insert(key, marine);
        System.out.println("Элемент добавлен с id=" + marine.getId());
    }
    @Override
    public String getDescription(){
        return "insert null {element} : добавить новый элемент с заданным ключом";
    }

}
