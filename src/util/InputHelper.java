package util;

import model.*;
import java.util.*;

//помощник ввода с консоли, дает методы для чтения примитивово, перечислений и составных объектов
public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner){
        this.scanner = scanner;
    }
    // читает строку. если nullable = true, пустая строка возвращается как null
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
    //читает целое число integer с проверкой min < x (если задано)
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
    // читает длинное целое Long с проверкой min < x<= max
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
    // читает целое число с плавающей точкой float с проверкой >0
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
    // читает значение перечисления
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
    // читает координаты
    public Coordinates readCoordinates() {
        Integer x = readInt("Введите координату x (целое, больше -514)", -514, false);
        Long y = readLong("Введите координату y (целое, ≤ 371)", null, 371L, false);
        return new Coordinates(x, y);
    }
    // читает главу
    public Chapter readChapter() {
        String name = readString("Введите название главы", false);
        Long count = readLong("Введите количество десантников в главе (>0, ≤1000)", 0L, 1000L, false);
        return new Chapter(name, count);
    }
    // читает объект SpaceMarine без id и creatioDate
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
