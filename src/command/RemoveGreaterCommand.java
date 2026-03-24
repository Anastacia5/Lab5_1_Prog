package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;

import java.util.Scanner;

public class RemoveGreaterCommand implements Command{
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        SpaceMarine reference = helper.readSpaceMarine();
        manager.removeGreater(reference);
        System.out.println("Удалены элементы, превышающие заданный");
    }
    @Override
    public String getDescription (){
        return "remove_greater {element} : удалить элементы, превышающие заданный";
    }
}
