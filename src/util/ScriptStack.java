package util;

import java.util.Set;
import java.util.HashSet;

/**
 * Класс для отслеживания выполняемых скриптов и предотвращения рекурсивных вызовов.
 * Хранит имена файлов скриптов, которые находятся в процессе выполнения.
 * Используется командой execute_script для обнаружения рекурсии.
 */
public class ScriptStack {
    private static final Set<String> runningScripts = new HashSet<>();
    /**
     * Проверяет, выполняется ли уже указанный скрипт.
     * @param fileName имя файла скрипта
     * @return true если скрипт уже выполняется, false в противном случае
     */
    public static boolean isRunning (String fileName){
        return runningScripts.contains(fileName);
    }
    /**
     * Добавляет имя файла в стек выполняющихся скриптов.
     * Вызывается перед началом выполнения скрипта.
     * @param fileName имя файла скрипта
     */
    public static void add(String fileName){
        runningScripts.add(fileName);
    }
    /**
     * Удаляет имя файла из стека выполняющихся скриптов.
     * Вызывается после завершения выполнения скрипта.
     * @param fileName имя файла скрипта
     */
    public static void remove (String fileName){
        runningScripts.remove(fileName);
    }
}
