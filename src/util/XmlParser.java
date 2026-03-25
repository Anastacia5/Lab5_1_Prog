package util;

import model.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Утилита для парсинга XML с использованием Scanner и OutputStreamWriter.
 * Формат:
 * <collection>
 *     <entry key="key1">
 *         <spacemarine>
 *             <id>1</id>
 *             ...
 *         </spacemarine>
 *     </entry>
 * </collection>
 */
public class XmlParser {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");

    /**
     * Загружает коллекцию из XML-файла, читая его через Scanner.
     * Парсит содержимое с помощью регулярных выражений.
     *
     * @param scanner Scanner для чтения файла
     * @return LinkedHashMap с загруженными элементами
     * @throws IOException если ошибка чтения файла
     * @throws ParseException если ошибка парсинга даты
     */
    public static LinkedHashMap<String, SpaceMarine> loadCollection(Scanner scanner) throws IOException, ParseException {
        LinkedHashMap<String, SpaceMarine> collection = new LinkedHashMap<>();
        StringBuilder content = new StringBuilder();
        while (scanner.hasNextLine()) {
            content.append(scanner.nextLine()).append("\n");
        }
        String xml = content.toString();

        Pattern entryPattern = Pattern.compile("<entry\\s+key=\"([^\"]+)\">(.*?)</entry>", Pattern.DOTALL);
        Matcher entryMatcher = entryPattern.matcher(xml);
        while (entryMatcher.find()) {
            String key = entryMatcher.group(1);
            String marineXml = entryMatcher.group(2);
            SpaceMarine marine = parseSpaceMarine(marineXml);
            collection.put(key, marine);
        }
        return collection;
    }
    /**
     * Парсит XML-представление одного SpaceMarine.
     * @param xml строка с XML-данными десантника
     * @return объект SpaceMarine
     * @throws ParseException если ошибка парсинга даты
     */
    private static SpaceMarine parseSpaceMarine(String xml) throws ParseException {
        Long id = Long.parseLong(extractTag(xml, "id"));
        String name = extractTag(xml, "name");
        Coordinates coords = parseCoordinates(extractTag(xml, "coordinates"));
        Date creationDate = DATE_FORMAT.parse(extractTag(xml, "creationDate"));
        Float health = Float.parseFloat(extractTag(xml, "health"));
        AstartesCategory category = AstartesCategory.valueOf(extractTag(xml, "category"));
        String weaponStr = extractTag(xml, "weaponType");
        Weapon weapon = weaponStr.isEmpty() ? null : Weapon.valueOf(weaponStr);
        String meleeStr = extractTag(xml, "meleeWeapon");
        MeleeWeapon melee = meleeStr.isEmpty() ? null : MeleeWeapon.valueOf(meleeStr);
        String chapterStr = extractTag(xml, "chapter");
        Chapter chapter = chapterStr.isEmpty() ? null : parseChapter(chapterStr);

        SpaceMarine marine = new SpaceMarine(name, coords, health, category, weapon, melee, chapter);
        marine.setId(id);
        marine.setCreationDate(creationDate);
        return marine;
    }
    /**
     * Парсит XML-представление координат.
     * @param xml строка с XML-данными координат
     * @return объект Coordinates
     */
    private static Coordinates parseCoordinates(String xml) {
        Integer x = Integer.parseInt(extractTag(xml, "x"));
        Long y = Long.parseLong(extractTag(xml, "y"));
        return new Coordinates(x, y);
    }
    /**
     * Парсит XML-представление главы.
     * @param xml строка с XML-данными главы
     * @return объект Chapter
     */
    private static Chapter parseChapter(String xml) {
        String name = extractTag(xml, "name");
        Long marinesCount = Long.parseLong(extractTag(xml, "marinesCount"));
        return new Chapter(name, marinesCount);
    }

    /**
     * Извлекает содержимое указанного XML-тега.
     * @param xml строка с XML-данными
     * @param tag имя тега
     * @return содержимое тега или пустая строка, если тег не найден
     */
    private static String extractTag(String xml, String tag) {
        Pattern p = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">", Pattern.DOTALL);
        Matcher m = p.matcher(xml);
        return m.find() ? m.group(1).trim() : "";
    }

    /**
     * Сохраняет коллекцию в XML-файл через OutputStreamWriter.
     * @param writer OutputStreamWriter для записи в файл
     * @param collection коллекция для сохранения
     * @throws IOException если ошибка записи в файл
     */
    public static void saveCollection(OutputStreamWriter writer, LinkedHashMap<String, SpaceMarine> collection) throws IOException {
        writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        writer.write("<collection>\n");
        for (Map.Entry<String, SpaceMarine> entry : collection.entrySet()) {
            writer.write("  <entry key=\"" + escapeXml(entry.getKey()) + "\">\n");
            writeSpaceMarine(writer, entry.getValue(), "    ");
            writer.write("  </entry>\n");
        }
        writer.write("</collection>\n");
        writer.flush();
    }
    /**
     * Записывает XML-представление одного SpaceMarine.
     * @param writer OutputStreamWriter для записи
     * @param m объект SpaceMarine
     * @param indent отступ для форматирования
     * @throws IOException если ошибка записи
     */
    private static void writeSpaceMarine(OutputStreamWriter writer, SpaceMarine m, String indent) throws IOException {
        writer.write(indent + "<spacemarine>\n");
        writer.write(indent + "  <id>" + m.getId() + "</id>\n");
        writer.write(indent + "  <name>" + escapeXml(m.getName()) + "</name>\n");
        writer.write(indent + "  <coordinates>\n");
        writer.write(indent + "    <x>" + m.getCoordinates().getX() + "</x>\n");
        writer.write(indent + "    <y>" + m.getCoordinates().getY() + "</y>\n");
        writer.write(indent + "  </coordinates>\n");
        writer.write(indent + "  <creationDate>" + DATE_FORMAT.format(m.getCreationDate()) + "</creationDate>\n");
        writer.write(indent + "  <health>" + m.getHealth() + "</health>\n");
        writer.write(indent + "  <category>" + m.getCategory() + "</category>\n");
        writer.write(indent + "  <weaponType>" + (m.getWeaponType() == null ? "" : m.getWeaponType()) + "</weaponType>\n");
        writer.write(indent + "  <meleeWeapon>" + (m.getMeleeWeapon() == null ? "" : m.getMeleeWeapon()) + "</meleeWeapon>\n");
        if (m.getChapter() != null) {
            writer.write(indent + "  <chapter>\n");
            writer.write(indent + "    <name>" + escapeXml(m.getChapter().getName()) + "</name>\n");
            writer.write(indent + "    <marinesCount>" + m.getChapter().getMarinesCount() + "</marinesCount>\n");
            writer.write(indent + "  </chapter>\n");
        } else {
            writer.write(indent + "  <chapter></chapter>\n");
        }
        writer.write(indent + "</spacemarine>\n");
    }

    /**
     * Экранирует специальные символы для корректного XML.
     * @param s строка для экранирования
     * @return экранированная строка
     */
    private static String escapeXml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}