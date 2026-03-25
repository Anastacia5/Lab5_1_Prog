import collection.CollectionManager;
import command.*;
import util.InputHelper;
import util.XmlParser;
import java.io.*;
import java.util.Scanner;
/**
 * Главный класс приложения.
 * Точка входа в программу. Отвечает за инициализацию коллекции,
 * регистрацию команд и основной цикл обработки пользовательского ввода.
 */
public class Main {
    public static void main(String[] args) {
        /**
         * Точка входа в программу.
         * Выполняет следующие действия:
         * 1. Получает имя файла из переменной окружения SPACE_MARINE_FILE
         * 2. Инициализирует менеджер коллекции
         * 3. Загружает коллекцию из файла (если существует)
         * 4. Регистрирует все команды
         * 5. Запускает интерактивный цикл обработки команд
         * @param args аргументы командной строки (не используются)
         */
        String fileName = System.getenv("SPACE_MARINE_FILE");
        if (fileName == null || fileName.isEmpty()) {
            System.err.println("Ошибка: переменная окружения SPACE_MARINE_FILE не установлена.");
            System.exit(1);
        }

        CollectionManager manager = new CollectionManager();

        // Загрузка коллекции из файла
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            manager.getCollection().putAll(XmlParser.loadCollection(fileScanner));
            System.out.println("Коллекция загружена из файла " + fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден, будет создана новая коллекция.");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке коллекции: " + e.getMessage());
            // Можно продолжить с пустой коллекцией
        }

        // Регистрация команд
        CommandInvoker invoker = new CommandInvoker();
        invoker.register("help", new HelpCommand(invoker));
        invoker.register("info", new InfoCommand());
        invoker.register("show", new ShowCommand());
        invoker.register("insert", new InsertCommand());
        invoker.register("update", new UpdateCommand());
        invoker.register("remove_key", new RemoveKeyCommand());
        invoker.register("clear", new ClearCommand());
        invoker.register("save", new SaveCommand(fileName));
        invoker.register("execute_script", new ExecuteScriptCommand(invoker));
        invoker.register("exit", new ExitCommand());
        invoker.register("remove_greater", new RemoveGreaterCommand());
        invoker.register("replace_if_greater", new ReplacelfGreaterCommand());
        invoker.register("replace_if_lowe", new ReplaceIfLoweCommand());
        invoker.register("group_counting_by_name", new GroupCountingByNameCommand());
        invoker.register("filter_greater_than_chapter", new FilterGreaterThanChapterCommand());
        invoker.register("print_unique_weapon_type", new PrintUniqueWeaponTypeCommand());

        // Основной цикл
        try (Scanner consoleScanner = new Scanner(System.in)) {
            InputHelper consoleHelper = new InputHelper(consoleScanner);
            while (true) {
                System.out.print("> ");
                String line = consoleScanner.nextLine().trim();
                if (line.isEmpty()) continue;
                invoker.executeCommand(line, consoleScanner, manager, consoleHelper);
            }
        }
    }
}