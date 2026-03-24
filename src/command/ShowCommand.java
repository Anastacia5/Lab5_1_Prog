package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;


public class ShowCommand implements Command{
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (manager.getCollection().isEmpty()){
            System.out.println("Коллекция пуста");
        } else {
            manager.getCollection().forEach((key, marine)->
                    System.out.println("Ключ: "+key+ " -> "+ marine));
        }
    }
    @Override
    public String getDescription(){
        return "show: вывести все элементы коллекции";
    }
}
