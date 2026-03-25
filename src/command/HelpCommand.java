package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;
/**
 * Команда help - выводит справку по всем доступным командам.
 * Показывает описание каждой зарегистрированной команды.
 * @author Ваше имя
 * @version 1.0
 */
public class HelpCommand implements Command {
    private final CommandInvoker invoker;
    /**
     * Конструктор команды help.
     * @param invoker инвокер команд для доступа к списку команд
     */
    public HelpCommand(CommandInvoker invoker){
        this.invoker=invoker;
    }
    /**
     * Выполняет команду help.
     * Выводит описание всех зарегистрированных команд.
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции (не используется)
     * @param helper помощник ввода (не используется)
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        invoker.getCommands().values().forEach(cmd-> System.out.println(cmd.getDescription()));
    }
    /**
     * Возвращает описание команды help.
     * @return строка с описанием
     */
    @Override
    public String getDescription(){
        return "help : вывести справку по доступным командам";
    }
}
