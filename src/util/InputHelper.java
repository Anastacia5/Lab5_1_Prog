package util;

import model.*;
import java.util.*;

/**
 * Вспомогательный класс для ввода данных с консоли
 * Предоставляет методы для чтения примитивных типов, перечислений и составных объектов
 * с валидацией вводимых значений и возможностью повторного ввода при ошибках.
 */
public class InputHelper {
    /** Сканер для чтения ввода из консоли */
    private final Scanner scanner;
    /**
     * Конструктор класса InputHelper.
     *
     * @param scanner объект Scanner для чтения ввода
     */
    public InputHelper(Scanner scanner){
        this.scanner = scanner;
    }

    /**
     * Читает строку из консоли.
     *
     * @param promt приглашения для ввода
     * @param nullable разрешено ли значение null (пустая строка)
     * @return введённая строка, или null если nullable = true и введена пустая строка
     */
    public String readString(String promt, boolean nullable){
        while (true){
            System.out.print(promt + ": ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty() && nullable) {
                return null;
            }
            if (line.isEmpty()){
                System.out.println("Ошибка: строка не может быть пустой");
            } else {
                return line;
            }
        }
    }
    /**
     * Читает целое число (Integer) с проверкой минимального значения.
     * @param promt приглашение к вводу
     * @param min минимальное допустимое значение (исключительно)
     * @param nullable разрешён ли null
     * @return введённое число или null, если nullable=true и введена пустая строка
     */
    public Integer readInt(String promt, Integer min, boolean nullable){
        while(true){
            String line = readString(promt, nullable);
            if (line == null && nullable);
            try{
                int val = Integer.parseInt(line);
                if (min != null && val <= min){
                    System.out.println("Ошибка: значение должно быть больше "+ min);
                    continue;
                }
                return val;
            } catch (NumberFormatException e){
                System.out.println("Ошибка6 введите целое число");
            }
        }
    }
    /**
     * Читает длинное целое число (Long) с проверкой минимального и максимального значений.
     * @param prompt приглашение к вводу
     * @param min минимальное допустимое значение (исключительно)
     * @param max максимальное допустимое значение (включительно)
     * @param nullable разрешён ли null
     * @return введённое число или null, если nullable=true и введена пустая строка
     */
    public Long readLong(String prompt, Long min, Long max, boolean nullable) {
        while (true) {
            String line = readString(prompt, nullable);
            if (line == null && nullable) return null;
            try {
                long val = Long.parseLong(line);
                if (min != null && val <= min) {
                    System.out.println("Ошибка: значение должно быть больше " + min);
                    continue;
                }
                if (max != null && val > max) {
                    System.out.println("Ошибка: значение должно быть не больше " + max);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }
    /**
     * Читает число с плавающей точкой (Float) с проверкой минимального значения.
     * @param prompt приглашение к вводу
     * @param min минимальное допустимое значение (исключительно)
     * @param nullable разрешён ли null
     * @return введённое число или null, если nullable=true и введена пустая строка
     */
    public Float readFloat(String prompt, Float min, boolean nullable) {
        while (true) {
            String line = readString(prompt, nullable);
            if (line == null && nullable) return null;
            try {
                float val = Float.parseFloat(line);
                if (min != null && val <= min) {
                    System.out.println("Ошибка: значение должно быть больше " + min);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            }
        }
    }
    /**
     * Читает значение перечисления (enum).
     * Выводит список допустимых значений перед вводом.
     * @param prompt приглашение к вводу
     * @param enumClass класс перечисления
     * @param nullable разрешён ли null
     * @return выбранная константа перечисления или null, если nullable=true и введена пустая строка
     * @param <T> тип перечисления
     */
    public <T extends Enum<T>> T readEnum(String prompt, Class<T> enumClass, boolean nullable) {
        T[] constants = enumClass.getEnumConstants();
        System.out.println("Доступные значения: " + Arrays.toString(constants));
        while (true) {
            String line = readString(prompt, nullable);
            if (line == null && nullable) return null;
            try {
                return Enum.valueOf(enumClass, line.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: введите одно из допустимых значений.");
            }
        }
    }
    /**
     * Читает координаты десантника.
     * Последовательно запрашивает x и y с установленными ограничениями.
     * @return объект Coordinates с введёнными значениями
     */
    public Coordinates readCoordinates() {
        Integer x = readInt("Введите координату x (целое, больше -514)", -514, false);
        Long y = readLong("Введите координату y (целое, ≤ 371)", null, 371L, false);
        return new Coordinates(x, y);
    }
    /**
     * Читает главу (Chapter).
     * Запрашивает название и количество десантников с проверкой ограничений.
     * @return объект Chapter с введёнными значениями
     */
    public Chapter readChapter() {
        String name = readString("Введите название главы", false);
        Long count = readLong("Введите количество десантников в главе (>0, ≤1000)", 0L, 1000L, false);
        return new Chapter(name, count);
    }
    /**
     * Читает все поля объекта SpaceMarine.
     * Поля id и creationDate не запрашиваются (генерируются автоматически).
     * Для nullable полей (weaponType, meleeWeapon) разрешён пустой ввод.
     * @return новый объект SpaceMarine с введёнными данными
     */
    public SpaceMarine readSpaceMarine() {
        String name = readString("Введите имя десантника", false);
        Coordinates coords = readCoordinates();
        Float health = readFloat("Введите здоровье (>0)", 0f, false);
        AstartesCategory category = readEnum("Введите категорию", AstartesCategory.class, false);
        Weapon weapon = readEnum("Введите тип оружия (или оставьте пустым для null)", Weapon.class, true);
        MeleeWeapon melee = readEnum("Введите тип ближнего оружия (или пусто для null)", MeleeWeapon.class, true);
        System.out.print("Есть ли глава? (y/n, по умолчанию n): ");
        String ans = scanner.nextLine().trim().toLowerCase();
        Chapter chapter = null;
        if (ans.equals("y") || ans.equals("yes")) {
            chapter = readChapter();
        }
        return new SpaceMarine(name, coords, health, category, weapon, melee, chapter);
    }
}
