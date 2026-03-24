package command;

import collection.CollectionManager;
import util.InputHelper;
import util.ScriptStack;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExecuteScriptCommand implements Command{
    private final CommandInvoker invoker;
    public ExecuteScriptCommand(CommandInvoker invoker){
        this.invoker=invoker;
    }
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
    @Override
    public String getDescription(){
        return "execute_script file-name : считать и исполнить скрипт из указанного файла";
    }
}
