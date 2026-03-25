package command;

import collection.CollectionManager;
import model.SpaceMarine;
import util.InputHelper;

import java.util.Scanner;
/**
 * Команда update - обновляет значение элемента коллекции по его id.
 * Требует указания id в аргументах команды, затем построчно запрашивает
 * новые значения всех полей объекта SpaceMarine.
 * Старые значения id и creationDate сохраняются.
 */
public class UpdateCommand implements Command{
    /**
     * Выполняет команду update.
     * Алгоритм выполнения:
     * 1. Проверяет наличие id в аргументах
     * 2. Преобразует аргумент в Long (id)
     * 3. Запрашивает у пользователя новые значения всех полей SpaceMarine
     * 4. Обновляет элемент в коллекции через менеджер (сохраняя старые id и дату)
     * @param args аргументы команды, содержащие id элемента для обновления
     * @param userScanner сканер для ввода (передаётся в helper)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода для чтения полей объекта
     * @throws IllegalArgumentException если id не указан или не является числом,или элемент с таким id не найден
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper){
        if (args == null || args.trim().isEmpty()){
            throw new IllegalArgumentException("Не указан id. Использование: update id {element}");
        }
        Long id;
        try {
            id = Long.parseLong(args.trim());
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("id должно быть числом");
        }
        SpaceMarine marine = helper.readSpaceMarine();
        manager.updateById(id, marine);
        System.out.println("Элемент с id= "+ id+ " обновлен");
    }

    /**
     * Возвращает описание команды update
     * @return строка с описание команды и форматом использования
     */
    @Override
    public String getDescription(){
        return "update id {element} : обновить значение по id";
    }
}
