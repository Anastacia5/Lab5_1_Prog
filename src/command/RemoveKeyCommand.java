package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Scanner;
/**
 * Команда remove_key - удаляет элемент из коллекции по его ключу.
 * Требует указания ключа в аргументах команды.
 * Если ключ не найден, выводит сообщение об ошибке.
 */
public class RemoveKeyCommand implements Command{
    /**
     * Выполняет команду remove_key.
     * Алгоритм выполнения:
     * 1. Проверяет наличие ключа в аргументах
     * 2. Удаляет элемент из коллекции через менеджер
     * 3. Выводит сообщение об успешном удалении
     * @param args аргументы команды, содержащие ключ элемента для удаления
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода (не используется)
     * @throws IllegalArgumentException если ключ не указан или не найден
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()){
            throw new IllegalArgumentException("Не указан ключю Использование: remove_key <ключ>");
        }
        String key = args.trim();
        manager.removeKey(key);
        System.out.println("Элемент с ключом '"+ key+ "' удален");
    }
    /**
     * Возвращает описание команды remove_key.
     * @return строка с описанием команды и форматом использования
     */
    @Override
    public String getDescription() {
        return "remove_key null : удалить элемент по ключу";
    }
}
