package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;

public class ExitCommand implements Command{
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        System.out.println("Завершение программы без сохранения");
        System.exit(0);
    }
    @Override
    public String getDescription(){
        return " exit : завершить программу (без сохранения)";
    }
}
