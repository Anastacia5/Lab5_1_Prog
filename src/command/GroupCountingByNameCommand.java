package command;

import collection.CollectionManager;
import util.InputHelper;
import java.util.Map;
import java.util.Scanner;

public class GroupCountingByNameCommand implements Command {
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper) {
        Map<String, Long> groups = manager.groupCountingByName();
        if (groups.isEmpty()) {
            System.out.println("Коллекция пуста.");
        } else {
            groups.forEach((name, count) -> System.out.println(name + ": " + count));
        }
    }

    @Override
    public String getDescription() {
        return "group_counting_by_name : сгруппировать по имени, вывести количество в каждой группе";
    }
}
