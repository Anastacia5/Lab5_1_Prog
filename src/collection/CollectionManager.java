package collection;

import model.SpaceMarine;
import model.Chapter;
import model.Weapon;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Менеджер коллекции LinkedHashMap.
 * Хранит все объекты, генерирует id, предоставляет методы для операций.
 */

public class CollectionManager {
    private final LinkedHashMap<String, SpaceMarine> collection = new LinkedHashMap<>();
    private final Date intializationDate = new Date();

    public CollectionManager () {}

    public LinkedHashMap<String, SpaceMarine> getCollection(){
        return collection;
    }
    public Date getIntializationDate(){
        return intializationDate;
    }
    // генерирует новый уникальный id (максимальный id в коллекции +1)
    public Long generateId(){
        return collection.values().stream()
                .mapToLong(SpaceMarine::getId)
                .max()
                .orElse(0L) +1;
    }
    // добавляет новый элемент с заданным ключом
    public void insert (String key, SpaceMarine marine){
        if (collection.containsKey(key)){
            throw new IllegalArgumentException("Ключ '"+ key + "' уже существует");
        }
        marine.setId(generateId());
        marine.setCreationDate(new Date());
        collection.put(key, marine);
    }
    // обновляет элемент по его id
    public void updateById(Long id, SpaceMarine newMarine){
        Optional<Map.Entry<String, SpaceMarine>> entry = collection.entrySet().stream()
                .filter(e -> e.getValue().getId().equals(id))
                .findFirst();
        if (entry.isEmpty()){
            throw new IllegalArgumentException("Элемент с id "+ id + " не найден");
        }
        newMarine.setId(id);
        newMarine.setCreationDate(entry.get().getValue().getCreationDate());
        collection.put(entry.get().getKey(), newMarine);
    }
    // удаляет элемент по ключу
    public void removeKey(String key){
        if (!collection.containsKey(key)){
            throw new IllegalArgumentException("Ключ '"+ key+ "' не найден");
        }
        collection.remove(key);
    }
    // очищает коллекцию
    public void clear(){
        collection.clear();
    }
    //возвращает информацию о коллекции
    public String getInfo(){
        return String.format("Тип: %s, Дата инициализации: %s, Количество элементов: %d",
                collection.getClass().getName(), intializationDate, collection.size());
    }
    //группировка элементов по полю name
    public Map<String, Long> groupCountingByName(){
        return collection.values().stream()
                .collect(Collectors.groupingBy(SpaceMarine:: getName, Collectors.counting()));
    }
    // фильтрует элементы, у которых chapter больше заданного (сравнение через compareTo)
    public List<SpaceMarine> filterGreaterThanChapter(Chapter chapter){
        return collection.values().stream()
                .filter(m -> m.getChapter() != null && m.getChapter().compareTo(chapter)> 0)
                .collect(Collectors.toList());
    }
    //возвращает множество уникальных типов оружия (weaponType), исключая null
    public Set<Weapon> getUniqueWeaponTypes(){
        return collection.values().stream()
                .map(SpaceMarine:: getWeaponType)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }
    // удаляет все элементы, превышающие заданный, сравниваем по health
    public void removeGreater(SpaceMarine reference){
        collection.entrySet().removeIf(entry ->{
            SpaceMarine m=entry.getValue();
            return m.getHealth() > reference.getHealth();
        });
    }
    // заменяет значение по ключу, если новое значение больше старого, сравниваем по health
    public boolean replaceIfGreater(String key, SpaceMarine newMarine){
        SpaceMarine old = collection.get(key);
        if (old == null){
            throw new IllegalArgumentException("Ключ не найден");
        }
        if (newMarine.getHealth() > old.getHealth()) {
            newMarine.setId(old.getId());
            newMarine.setCreationDate(old.getCreationDate());
            collection.put(key, newMarine);
            return true;
        }
        return false;
    }
    // заменяет значение по ключу, если новое значение меньше старого, по health
    public boolean replaceIfLowe(String key, SpaceMarine newMarine){
        SpaceMarine old = collection.get(key);
        if (old == null){
            throw new IllegalArgumentException("Ключ не найден");
        }
        if (newMarine.getHealth() < old.getHealth()) {
            newMarine.setId(old.getId());
            newMarine.setCreationDate(old.getCreationDate());
            collection.put(key, newMarine);
            return true;
        }
        return false;
    }
}
