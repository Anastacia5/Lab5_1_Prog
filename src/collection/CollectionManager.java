package collection;

import model.SpaceMarine;
import model.Chapter;
import model.Weapon;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Менеджер коллекции, управляющий хранением объектов SpaceMarine
 * Использует LinkedHashMap для сохранения порядка вставки элементов
 * Предоставляет методы для всех операций с коллекцией: добавление, удаление, обновление, поиск,
 * фильтрация и группировка
 */

public class CollectionManager {
    /** Основное хранилище коллекции (ключ - строка, значение - SpaceMarine) */
    private final LinkedHashMap<String, SpaceMarine> collection = new LinkedHashMap<>();
    /** Дата инициализации менеджера (создания коллекции) */
    private final Date intializationDate = new Date();
    /**
     * Конструктор менеджера коллекции.
     * Создаёт пустую коллекцию с текущей датой инициализации.
     */
    public CollectionManager () {}
    /**
     * Возвращает ссылку на внутреннюю коллекцию.
     *
     * @return LinkedHashMap с элементами коллекции
     */
    public LinkedHashMap<String, SpaceMarine> getCollection(){
        return collection;
    }
    /**
     * Возвращает дату инициализации коллекции.
     *
     * @return дата создания менеджера
     */
    public Date getIntializationDate(){
        return intializationDate;
    }
    /**
     * Генерирует новый уникальный идентификатор для элемента коллекции.
     * Id вычисляется как максимальный существующий id + 1.
     * Если коллекция пуста, возвращает 1.
     * @return новый уникальный id
     */
    public Long generateId(){
        return collection.values().stream()
                .mapToLong(SpaceMarine::getId)
                .max()
                .orElse(0L) +1;
    }
    /**
     * Добавляет новый элемент в коллекцию с указанным ключом.
     * Автоматически генерирует id и дату создания.
     * @param key ключ, по которому будет храниться элемент
     * @param marine добавляемый объект SpaceMarine
     * @throws IllegalArgumentException если ключ уже существует
     */
    public void insert (String key, SpaceMarine marine){
        if (collection.containsKey(key)){
            throw new IllegalArgumentException("Ключ '"+ key + "' уже существует");
        }
        marine.setId(generateId());
        marine.setCreationDate(new Date());
        collection.put(key, marine);
    }
    /**
     * Обновляет существующий элемент по его id.
     * Сохраняет старые значения id и даты создания, обновляет все остальные поля.
     * @param id идентификатор элемента для обновления
     * @param newMarine новый объект SpaceMarine с обновлёнными данными
     * @throws IllegalArgumentException если элемент с указанным id не найден
     */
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
    /**
     * Удаляет элемент из коллекции по ключу.
     * @param key ключ элемента для удаления
     * @throws IllegalArgumentException если ключ не найден
     */
    public void removeKey(String key){
        if (!collection.containsKey(key)){
            throw new IllegalArgumentException("Ключ '"+ key+ "' не найден");
        }
        collection.remove(key);
    }
    /**
     * Очищает всю коллекцию, удаляя все элементы.
     */
    public void clear(){
        collection.clear();
    }
    /**
     * Возвращает информацию о коллекции: тип, дату инициализации, количество элементов.
     * @return строка с информацией о коллекции
     */
    public String getInfo(){
        return String.format("Тип: %s, Дата инициализации: %s, Количество элементов: %d",
                collection.getClass().getName(), intializationDate, collection.size());
    }
    /**
     * Группирует элементы коллекции по полю name и подсчитывает количество в каждой группе.
     * @return Map, где ключ - имя, значение - количество элементов с таким именем
     */
    public Map<String, Long> groupCountingByName(){
        return collection.values().stream()
                .collect(Collectors.groupingBy(SpaceMarine:: getName, Collectors.counting()));
    }
    /**
     * Фильтрует элементы коллекции, оставляя только те, у которых chapter больше заданного.
     * Сравнение производится по имени главы (лексикографически).
     * @param chapter эталонная глава для сравнения
     * @return список элементов, удовлетворяющих условию
     */
    public List<SpaceMarine> filterGreaterThanChapter(Chapter chapter){
        return collection.values().stream()
                .filter(m -> m.getChapter() != null && m.getChapter().compareTo(chapter)> 0)
                .collect(Collectors.toList());
    }
    /**
     * Возвращает множество уникальных типов дальнобойного оружия.
     * Значения null исключаются из результата.
     * @return Set уникальных типов оружия
     */
    public Set<Weapon> getUniqueWeaponTypes(){
        return collection.values().stream()
                .map(SpaceMarine:: getWeaponType)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }
    /**
     * Удаляет из коллекции все элементы, у которых значение health больше, чем у эталонного.
     * @param reference эталонный объект SpaceMarine
     */
    public void removeGreater(SpaceMarine reference){
        collection.entrySet().removeIf(entry ->{
            SpaceMarine m=entry.getValue();
            return m.getHealth() > reference.getHealth();
        });
    }
    /**
     * Заменяет значение по ключу, если здоровье нового элемента больше здоровья старого.
     * @param key ключ элемента для замены
     * @param newMarine новый объект SpaceMarine
     * @return true если замена произошла, false если новое здоровье не больше
     * @throws IllegalArgumentException если ключ не найден
     */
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
    /**
     * Заменяет значение по ключу, если здоровье нового элемента меньше здоровья старого.
     * @param key ключ элемента для замены
     * @param newMarine новый объект SpaceMarine
     * @return true если замена произошла, false если новое здоровье не меньше
     * @throws IllegalArgumentException если ключ не найден
     */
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
