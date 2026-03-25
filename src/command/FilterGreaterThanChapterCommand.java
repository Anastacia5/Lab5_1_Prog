package command;

import collection.CollectionManager;
import model.Chapter;
import model.SpaceMarine;
import util.InputHelper;
import java.util.List;
import java.util.Scanner;
/**
 * Команда filter_greater_than_chapter - выводит элементы, значение поля chapter которых больше заданного.
 * Сравнение производится по имени главы (лексикографически) через метод compareTo.
 * Пользователь вводит эталонную главу, после чего выводятся все элементы,
 * у которых глава не null и compareTo(эталон) > 0.
 */
public class FilterGreaterThanChapterCommand implements Command {
    /**
     * Выполняет команду filter_greater_than_chapter.
     * Алгоритм выполнения:
     * 1. Запрашивает у пользователя эталонную главу Chapter
     * 2. Вызывает метод filterGreaterThanChapter у менеджера коллекции
     * 3. Выводит отфильтрованные элементы
     * 4. Если подходящих элементов нет, выводит соответствующее сообщение
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (передаётся в helper)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода для чтения эталонной главы
     */
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper) {
        // В ТЗ: filter_greater_than_chapter chapter - нужно ввести объект Chapter построчно.
        // Мы запросим главу у пользователя.
        Chapter chapter = helper.readChapter();
        List<SpaceMarine> result = manager.filterGreaterThanChapter(chapter);
        if (result.isEmpty()) {
            System.out.println("Нет элементов с главой больше заданной.");
        } else {
            result.forEach(System.out::println);
        }
    }

    /**
     * Возвращает описание команды filter_greater_than_chapter.
     * @return строка с описание команды и ее назначением
     */
    @Override
    public String getDescription() {
        return "filter_greater_than_chapter chapter : вывести элементы, chapter которых больше заданного (сравнение по имени)";
    }
}