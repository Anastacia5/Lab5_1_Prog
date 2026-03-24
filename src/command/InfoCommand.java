package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;


public class InfoCommand implements Command{
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        System.out.println(manager.getInfo());
    }
    @Override
    public String getDescription (){
        return "info : вывести информацию о коллекции";
    }
}
