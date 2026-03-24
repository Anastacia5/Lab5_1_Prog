package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;

import java.util.Scanner;

public class UpdateCommand implements Command{
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()){
            throw new IllegalArgumentException("Не указан id. Использование: update id {element}");
        }
        Long id;
        try {
            id = Long.parseLong(args.trim());
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("id должно быть числом");
        }
        SpaceMarine marine = helper.readSpaceMarine();
        manager.updateById(id, marine);
        System.out.println("Элемент с id= "+ id+ " обновлен");
    }
    @Override
    public String getDescription(){
        return "update id {element} : обновить значение по id";
    }
}
