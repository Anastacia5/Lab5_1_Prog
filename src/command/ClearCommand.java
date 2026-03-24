package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Scanner;

public class ClearCommand implements Command{
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        manager.clear();
        System.out.println("Коллекция очищена");
    }
    @Override
    public String getDescription(){
        return "clear : очистить коллекцию";
    }
}
