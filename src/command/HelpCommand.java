package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;

public class HelpCommand implements Command {
    private final CommandInvoker invoker;

    public HelpCommand(CommandInvoker invoker){
        this.invoker=invoker;
    }
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        invoker.getCommands().values().forEach(cmd-> System.out.println(cmd.getDescription()));
    }
    @Override
    public String getDescription(){
        return "help : вывести справку по доступным командам";
    }
}
