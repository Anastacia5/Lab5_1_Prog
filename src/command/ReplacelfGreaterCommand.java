package command;

import collection.CollectionManager;
import util.InputHelper;

import java.util.Scanner;
import model.SpaceMarine;
/**
 * Команда replace_if_greater - заменяет значение по ключу, если новое значение больше старого.
 * Сравнение производится по полю health (здоровье).
 * Требует указания ключа в аргументах, затем построчный ввод нового объекта.
 * Замена происходит только если health нового объекта > health старого объекта.
 */
public class ReplacelfGreaterCommand implements Command{
    /**
     * Выполняет команду replace_if_greater.
     * Алгоритм выполнения:
     * 1. Проверяет наличие ключа в аргументах
     * 2. Запрашивает у пользователя новый объект SpaceMarine
     * 3. Вызывает метод replaceIfGreater у менеджера коллекции
     * 4. Выводит сообщение о результате операции
     * @param args аргументы команды, содержащие ключ элемента для замены
     * @param userScanner сканер для ввода (передаётся в helper)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода для чтения нового объекта
     * @throws IllegalArgumentException если ключ не указан или не найден
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()) {
            throw new IllegalArgumentException("Не указан ключ. Использование: replace_if_greater null {element}");
        }
        String key = args.trim();
        SpaceMarine newMarine = helper.readSpaceMarine();
        boolean replaced = manager.replaceIfGreater(key, newMarine);
        if (replaced) {
            System.out.println("Значение по ключу '" + key + "' заменено (новое больше старого по health).");
        } else {
            System.out.println("Замена не произведена: новое значение не больше старого.");
        }
    }
    /**
     * Возвращает описание команды replace_if_greater.
     * @return строка с описанием команды и форматом использования
     */
    @Override
    public String getDescription(){
        return "replace_if_greater null {element} : заменить по ключу, если новое значение больше";
    }
}
