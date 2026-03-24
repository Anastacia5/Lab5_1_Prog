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
     * Загружает коллекцию из файла, читая его через Scanner.
     */
    public static LinkedHashMap<String, SpaceMarine> loadCollection(Scanner scanner) throws IOException, ParseException {
        LinkedHashMap<String, SpaceMarine> collection = new LinkedHashMap<>();
        StringBuilder content = new StringBuilder();
        while (scanner.hasNextLine()) {
            content.append(scanner.nextLine()).append("\n");
        }
        String xml = content.toString();

        // Ищем все entry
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

    private static SpaceMarine parseSpaceMarine(String xml) throws ParseException {
        // Парсим простые теги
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

    private static Coordinates parseCoordinates(String xml) {
        Integer x = Integer.parseInt(extractTag(xml, "x"));
        Long y = Long.parseLong(extractTag(xml, "y"));
        return new Coordinates(x, y);
    }

    private static Chapter parseChapter(String xml) {
        String name = extractTag(xml, "name");
        Long marinesCount = Long.parseLong(extractTag(xml, "marinesCount"));
        return new Chapter(name, marinesCount);
    }

    /**
     * Извлекает содержимое тега (первое вхождение).
     */
    private static String extractTag(String xml, String tag) {
        Pattern p = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">", Pattern.DOTALL);
        Matcher m = p.matcher(xml);
        return m.find() ? m.group(1).trim() : "";
    }

    /**
     * Сохраняет коллекцию в файл через OutputStreamWriter.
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
     * Экранирует спецсимволы XML.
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