package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;
/**
 * Команда exit - завершает работу программы без сохранения коллекции.
 * Принудительно завершает JVM с кодом 0.
 * @author Ваше имя
 * @version 1.0
 */
public class ExitCommand implements Command{
    /**
     * Выполняет команду exit.
     * Завершает программу с сообщением о выходе.
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции (не используется)
     * @param helper помощник ввода (не используется)
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        System.out.println("Завершение программы без сохранения");
        System.exit(0);
    }
    /**
     * Возвращает описание команды exit.
     * @return строка с описанием
     */
    @Override
    public String getDescription(){
        return " exit : завершить программу (без сохранения)";
    }
}
