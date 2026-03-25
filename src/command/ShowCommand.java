package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;

/**
 * Команда show - выводит все элементы коллекции.
 * Отображает каждый элемент коллекции в формате "ключ -> значение".
 * Если коллекция пуста, выводит соответствующее сообщение.
 */
public class ShowCommand implements Command{
    /**
     * Выполняет команду show.
     * Перебирает все элементы коллекции и выводит их строковое представление.
     * Для каждого элемента выводится ключ и значение (вызов toString() у SpaceMarine).
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции, содержащий элементы
     * @param helper помощник ввода (не используется)
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (manager.getCollection().isEmpty()){
            System.out.println("Коллекция пуста");
        } else {
            manager.getCollection().forEach((key, marine)->
                    System.out.println("Ключ: "+key+ " -> "+ marine));
        }
    }
    /**
     * Возвращает описание команды show.
     * @return строка с описанием команды и её назначением
     */
    @Override
    public String getDescription(){
        return "show: вывести все элементы коллекции";
    }
}
