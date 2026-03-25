package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Scanner;
/**
 * Команда clear - очищает всю коллекцию.
 * Удаляет все элементы из коллекции, оставляя её пустой.
 */
public class ClearCommand implements Command{
    /**
     * Выполняет команду clear.
     * Очищает коллекцию через менеджер и выводит сообщение об успешном выполнении.
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода (не используется)
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        manager.clear();
        System.out.println("Коллекция очищена");
    }
    /**
     * Возвращает описание команды clear.
     * @return строка с описанием команды и её назначением
     */
    @Override
    public String getDescription(){
        return "clear : очистить коллекцию";
    }
}
