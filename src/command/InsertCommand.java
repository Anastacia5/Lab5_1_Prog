package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;
import java.util.Scanner;
/**
 * Команда insert - добавляет новый элемент в коллекцию с заданным ключом.
 * Требует указания ключа в аргументах команды, затем построчно запрашивает
 * все поля объекта SpaceMarine (кроме id и creationDate, которые генерируются автоматически).
 */
public class InsertCommand implements Command{
    /**
     * Выполняет команду insert.
     * Алгоритм выполнения:
     * 1. Проверяет наличие ключа в аргументах
     * 2. Проверяет уникальность ключа (ключ не должен существовать)
     * 3. Запрашивает у пользователя все поля SpaceMarine через InputHelper
     * 4. Добавляет элемент в коллекцию через менеджер (id и дата генерируются автоматически)
     * @param args аргументы команды, содержащие ключ для нового элемента
     * @param userScanner сканер для ввода (передаётся в helper)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода для чтения полей объекта
     * @throws IllegalArgumentException если ключ не указан или уже существует
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()){
            throw new IllegalArgumentException("Не указан ключю Использование: insert <ключ>");
        }
        String key = args.trim();
        if (manager.getCollection().containsKey(key)){
            throw new IllegalArgumentException("Ключ '"+key+ "' уже существует");
        }
        SpaceMarine marine = helper.readSpaceMarine();
        manager.insert(key, marine);
        System.out.println("Элемент добавлен с id=" + marine.getId());
    }
    /**
     * Возвращает описание команды insert.
     * @return строка с описанием команды и форматом использования
     */
    @Override
    public String getDescription(){
        return "insert null {element} : добавить новый элемент с заданным ключом";
    }

}
