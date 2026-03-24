package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Scanner;

public interface Command {

/**
 * Выполняет команду
 * @param args аргументы команды
 * @param userScanner сканнер для чтения ввода
 * @param manager менеджер коллекции
 * @param helper помощник ввода
 * @throws Exception
 */
    void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper) throws Exception;
    String getDescription();
}
