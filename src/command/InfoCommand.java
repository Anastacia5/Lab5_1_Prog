package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;

/**
 * Команда info - выводит информацию о коллекции.
 * Показывает тип коллекции, дату инициализации и количество элементов.
 * @author Ваше имя
 * @version 1.0
 */
public class InfoCommand implements Command{
    /**
     * Выполняет команду info.
     * Выводит в стандартный поток вывода информацию о коллекции:
     * - тип коллекции (LinkedHashMap)
     * - дату создания коллекции
     * - текущее количество элементов
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции, содержащий информацию
     * @param helper помощник ввода (не используется)
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        System.out.println(manager.getInfo());
    }
    /**
     * Возвращает описание команды info.
     * @return строка с описанием команды и её назначением
     */
    @Override
    public String getDescription (){
        return "info : вывести информацию о коллекции";
    }
}
