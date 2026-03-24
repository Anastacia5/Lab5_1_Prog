package command;

import collection.CollectionManager;
import util.InputHelper;
import util.XmlParser;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class SaveCommand implements Command{
    private final String fileName;

    public SaveCommand(String fileName){
        this.fileName= fileName;
    }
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
    @Override
    public String getDescription (){
        return "save : сохранить коллекцию в файл";
    }
}
