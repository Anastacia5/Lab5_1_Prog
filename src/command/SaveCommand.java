package command;

import collection.CollectionManager;
import util.InputHelper;
import util.XmlParser;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Scanner;
/**
 * Команда save - сохраняет текущую коллекцию в XML-файл.
 * Использует путь из переменной окружения SPACE_MARINE_FILE.
 * @author Ваше имя
 * @version 1.0
 */
public class SaveCommand implements Command{
    /** Имя файла для сохранения */
    private final String fileName;
    /**
     * Конструктор команды save.
     * @param fileName имя файла, в который будет сохранена коллекция
     */
    public SaveCommand(String fileName){
        this.fileName= fileName;
    }
    /**
     * Выполняет команду save.
     * Сохраняет коллекцию в XML-файл с помощью XmlParser.
     * @param args аргументы команды (не используются)
     * @param userScanner сканер для ввода (не используется)
     * @param manager менеджер коллекции
     * @param helper помощник ввода (не используется)
     * @throws IOException если ошибка записи в файл
     */
    @Override
    public void execute (String args, Scanner userScanner, CollectionManager manager, InputHelper helper) throws IOException{
        try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(fileName))){
            XmlParser.saveCollection(writer, manager.getCollection());
            System.out.println("Коллекция сохранения в файл "+ fileName);
        } catch (IOException e){
            System.out.println("Ошибка при сохранении: "+ e.getMessage());
            throw e;
        }
    }
    /**
     * Возвращает описание команды save.
     * @return строка с описанием
     */
    @Override
    public String getDescription (){
        return "save : сохранить коллекцию в файл";
    }
}
