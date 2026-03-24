package command;

import collection.CollectionManager;
import model.Weapon;
import util.InputHelper;
import java.util.Scanner;
import java.util.Set;

public class PrintUniqueWeaponTypeCommand implements Command {
    @Override
    public void execute(String args, Scanner userScanner, CollectionManager manager, InputHelper helper) {
        Set<Weapon> unique = manager.getUniqueWeaponTypes();
        if (unique.isEmpty()) {
            System.out.println("Нет уникальных типов оружия (все null или коллекция пуста).");
        } else {
            System.out.println("Уникальные типы оружия:");
            unique.forEach(System.out::println);
        }
    }

    @Override
    public String getDescription() {
        return "print_unique_weapon_type : вывести уникальные значения поля weaponType";
    }
}