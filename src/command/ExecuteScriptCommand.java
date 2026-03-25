package command;

import collection.CollectionManager;
import util.InputHelper;
import util.ScriptStack;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * Команда execute_script - выполняет скрипт из указанного файла.
 * Читает файл построчно и выполняет каждую строку как команду.
 * Поддерживает вложенные скрипты с защитой от рекурсии.
 */
public class ExecuteScriptCommand implements Command{
    private final CommandInvoker invoker;
    /**
     * Конструктор команды execute_script.
     * @param invoker инвокер команд, используемый для выполнения команд из скрипта
     */
    public ExecuteScriptCommand(CommandInvoker invoker){
        this.invoker=invoker;
    }
    /**
     * Выполняет команду execute_script.
     * Алгоритм выполнения:
     * 1. Проверяет наличие имени файла в аргументах
     * 2. Проверяет существование файла
     * 3. Проверяет, не выполняется ли уже этот скрипт (предотвращение рекурсии)
     * 4. Добавляет имя файла в стек выполняющихся скриптов
     * 5. Построчно читает файл и выполняет каждую команду
     * 6. После выполнения удаляет имя файла из стека
     * @param args аргументы команды, содержащие имя файла скрипта
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции для выполнения операций
     * @param helper помощник ввода (не используется, используется новый для файла)
     * @throws FileNotFoundException если файл не найден
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper) throws FileNotFoundException{
        if (args == null || args.trim().isEmpty()){
            throw new IllegalAccessError("Не указано имя файла. Использование: execute_script file_name");
        }
        String fileName = args.trim();
        File file = new File(fileName);
        if (!file.exists()){
            throw new FileNotFoundException("Файл не найден: "+ fileName);
        }
        if (ScriptStack.isRunning(fileName)){
            System.out.println("Обнаружена рекурсия. Скрипт "+ fileName+ " уже выполняется. Пропускаем");
            return;
        }
        ScriptStack.add(fileName);
        try(Scanner scriptScanner = new Scanner(file)){
            InputHelper scriptHelper = new InputHelper(scriptScanner);
            while (scriptScanner.hasNextLine()){
                String line = scriptScanner.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                System.out.println("Выполняется: "+ line);
                invoker.executeCommand(line, scriptScanner, manager, scriptHelper);
            }
        }finally {
            ScriptStack.remove(fileName);
        }
    }
    /**
     * Возвращает описание команды execute_script.
     * @return строка с описанием команды и форматом использования
     */
    @Override
    public String getDescription(){
        return "execute_script file-name : считать и исполнить скрипт из указанного файла";
    }
}
