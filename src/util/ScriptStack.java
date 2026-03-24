package util;

import java.util.Set;
import java.util.HashSet;

public class ScriptStack {
    private static final Set<String> runningScripts = new HashSet<>();

    public static boolean isRunning (String fileName){
        return runningScripts.contains(fileName);
    }
    public static void add(String fileName){
        runningScripts.add(fileName);
    }
    public static void remove (String fileName){
        runningScripts.remove(fileName);
    }
}
