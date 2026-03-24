package command;

import collection.CollectionManager;
import model.Chapter;
import model.SpaceMarine;
import util.InputHelper;
import java.util.List;
import java.util.Scanner;

public class FilterGreaterThanChapterCommand implements Command {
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

    @Override
    public String getDescription() {
        return "filter_greater_than_chapter chapter : вывести элементы, chapter которых больше заданного (сравнение по имени)";
    }
}