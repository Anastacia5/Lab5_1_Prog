package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Scanner;

/**
 * Интерфейс для всех команд интерактивного режима.
 * Каждая команда должна реализовывать метод execute и предоставлять описание.
 * @author Ваше имя
 * @version 1.0
 */
public interface Command {

/**
 * Выполняет команду
 * @param args аргументы команды
 * @param userScanner сканнер для чтения ввода
 * @param manager менеджер коллекции
 * @param helper помощник ввода
 * @throws Exception если при выполнении команды произошла ошибка
 */
    void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper) throws Exception;
    /**
     * Возвращает описание команды для справки.
     * @return строка с описанием команды
     */
    String getDescription();
}
