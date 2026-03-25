package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;

import java.util.Scanner;
/**
 * Команда remove_greater - удаляет из коллекции все элементы, превышающие заданный.
 * Сравнение производится по полю health (здоровье).
 * Пользователь вводит эталонный объект, после чего удаляются все элементы,
 * у которых значение health больше, чем у эталонного.
 */
public class RemoveGreaterCommand implements Command{
    /**
     * Выполняет команду remove_greater.
     * Алгоритм выполнения:
     * 1. Запрашивает у пользователя эталонный объект SpaceMarine
     * 2. Вызывает метод removeGreater у менеджера коллекции
     * 3. Выводит сообщение об успешном удалении
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (передаётся в helper)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода для чтения эталонного объекта
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        SpaceMarine reference = helper.readSpaceMarine();
        manager.removeGreater(reference);
        System.out.println("Удалены элементы, превышающие заданный");
    }
    /**
     * Возвращает описание команды remove_greater.
     * @return строка с описанием команды и её назначением
     */
    @Override
    public String getDescription (){
        return "remove_greater {element} : удалить элементы, превышающие заданный";
    }
}
