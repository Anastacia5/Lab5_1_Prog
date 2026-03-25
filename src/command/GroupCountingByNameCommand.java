package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Map;
import java.util.Scanner;
/**
 * Команда group_counting_by_name - группирует элементы коллекции по значению поля name.
 * Для каждого уникального имени подсчитывается количество элементов с таким именем.
 * Результат выводится в формате "имя: количество".
 */
public class GroupCountingByNameCommand implements Command {
    /**
     * Выполняет команду group_counting_by_name.
     * Алгоритм выполнения:
     * 1. Вызывает метод groupCountingByName у менеджера коллекции
     * 2. Если коллекция пуста, выводит сообщение
     * 3. Иначе выводит каждую группу в формате "имя: количество"
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода (не используется)
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper) {
        Map<String, Long> groups = manager.groupCountingByName();
        if (groups.isEmpty()) {
            System.out.println("Коллекция пуста.");
        } else {
            groups.forEach((name, count) -> System.out.println(name + ": " + count));
        }
    }
    /**
     * Возвращает описание команды group_counting_by_name.
     * @return строка с описанием команды и её назначением
     */
    @Override
    public String getDescription() {
        return "group_counting_by_name : сгруппировать по имени, вывести количество в каждой группе";
    }
}
