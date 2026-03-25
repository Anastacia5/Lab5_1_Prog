package command;

import collection.CollectionManager;
import model.Weapon;
import util.InputHelper;
import java.util.Scanner;
import java.util.Set;
/**
 * Команда print_unique_weapon_type - выводит уникальные значения поля weaponType.
 * Собирает все не-null значения weaponType из коллекции и выводит их в виде множества.
 * Если все значения null или коллекция пуста, выводит соответствующее сообщение.
 */

public class PrintUniqueWeaponTypeCommand implements Command {
    /**
     * Выполняет команду print_unique_weapon_type.
     * Алгоритм выполнения:
     * 1. Вызывает метод getUniqueWeaponTypes у менеджера коллекции
     * 2. Если множество пусто, выводит сообщение об отсутствии уникальных значений
     * 3. Иначе выводит все уникальные типы оружия
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции для выполнения операции
     * @param helper помощник ввода (не используется)
     */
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
    /**
     * Возвращает описание команды print_unique_weapon_type.
     * @return строка с описанием команды и её назначением
     */
    @Override
    public String getDescription() {
        return "print_unique_weapon_type : вывести уникальные значения поля weaponType";
    }
}