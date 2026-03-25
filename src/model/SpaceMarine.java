package model;

import java.util.Date;
import java.util.logging.LogManager;

/**
 * Основной класс космического десантника.
 * Хранит всю информацию о десантнике: id, имя, координаты, здоровье, категорию, вооружение.
 * Поля id и creationDate генерируются автоматически.
 */
public class SpaceMarine {
    private Long id;
    private String name;
    private Coordinates coordinates;
    private Date creationDate;
    private Float health;
    private AstartesCategory category;
    private Weapon weaponType;
    private MeleeWeapon meleeWeapon;
    private Chapter chapter;

    /**
     *Конструктор для создания нового десантника
     * @param name имя десантника
     * @param coordinates координаты
     * @param health здоровье
     * @param category категории
     * @param weaponType тип оружия
     * @param meleeWeapon тип оружия ближнего боя
     * @param chapter глава
     * @throws IllegalArgumentException если какой-либо из обязательных параметров не проходит валидацию
     */
    public SpaceMarine (String name, Coordinates coordinates, Float health, AstartesCategory category,
            Weapon weaponType, MeleeWeapon meleeWeapon, Chapter chapter){
        setName(name);
        setCoordinates(coordinates);
        setHealth(health);
        setCategory(category);
        setWeaponType(weaponType);
        setMeleeWeapon(meleeWeapon);
        setChapter(chapter);
    }
    /** @return уникальный идентификатор*/
    public Long getId(){
        return id;
    }
    /**
     * Устанавливает уникальный идентификатор десантника
     * @param id идентификатор для установки (используется при загрузке)
     */
    public void setId(Long id){
        if (id == null || id <=0){
            throw new IllegalArgumentException("id должен быть >0");
        }
        this.id= id;
    }
    /**
     * Возвращает имя десантника
     * @return имя десантника
     * */
    public String getName(){
        return name;
    }

    /**
     * Устанавливает имя десантника
     * @param name имя десантника
     * @throws IllegalArgumentException если имя null или пустое
     */
    public void setName(String name){
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name не может быть пустым");
        }
        this.name= name;
    }
    /**
     * Возвращает координаты десантника
     * @return координаты десантника
     */
    public Coordinates getCoordinates(){
        return coordinates;
    }

    /**
     * Устанавливает координаты десантника
     * @param coordinates координаты десантника
     * @throws IllegalArgumentException если coordinates равен null
     */
    public void setCoordinates(Coordinates coordinates){
        if (coordinates == null){
            throw new IllegalArgumentException("coordinated не может быть null");
        }
        this.coordinates = coordinates;
    }
    /**
     * Возвращает дату создания
     * @return дата создания
     */
    public Date getCreationDate(){
        return creationDate;
    }
    /**
     * Устанавливает дату создания записи
     * @param creationDate дата создания (используется при загрузке)
     * @throws IllegalArgumentException если creationDate равен null
     */
    public void setCreationDate(Date creationDate){
        if (creationDate == null){
            throw new IllegalArgumentException("creationDate не может быть null");
        }
        this.creationDate= creationDate;
    }
    /**
     * Возвращает уровень здоровья
     * @return здоровье десантника
     */
    public Float getHealth(){
        return health;
    }

    /**
     * Устанавливает уровень здоровья десантника
     * @param health здоровья десантника
     * @throws IllegalArgumentException если health равен null или <= 0
     */
    public void setHealth(Float health){
        if (health == null) {
            throw new IllegalArgumentException("health не может быть null");
        }
        if (health <= 0){
            throw new IllegalArgumentException("health должно быть >0");
        }
        this.health = health;
    }
    /**
     * Возвращает категорию десантника
     * @return категория десантника
     */
    public AstartesCategory getCategory(){
        return category;
    }

    /**
     * Устанавливает категорию десантника
     * @param category категория десантника
     * @throws IllegalArgumentException если category равен null
     */
    public void setCategory(AstartesCategory category){
        if (category == null){
            throw new IllegalArgumentException("category не может быть null");
        }
        this.category = category;
    }
    /**
     * Возвращает тип основного оружия десантника
     * @return тип основного оружия  */
    public Weapon getWeaponType(){
        return weaponType;
    }

    /**
     * Устанавливает тип основного оружия
     * @param weaponType  тип основного оружия
     */
    public void setWeaponType(Weapon weaponType){
        this.weaponType= weaponType;
    }
    /** @return тип оружия ближнего боя */
    public MeleeWeapon getMeleeWeapon(){
        return meleeWeapon;
    }
    /**
     * Устанавливает тип оружия ближнего боя десантника.
     *
     * @param meleeWeapon тип оружия ближнего боя (может быть null)
     */
    public void setMeleeWeapon(MeleeWeapon meleeWeapon){
        this.meleeWeapon=meleeWeapon;
    }
    /** @return глава десантника */
    public Chapter getChapter(){
        return chapter;
    }
    /**
     * Устанавливает главу десантника.
     *
     * @param chapter глава десантника (может быть null)
     */
    public void setChapter(Chapter chapter){
        this.chapter =chapter;
    }

    /**
     * Возвращает строковое представление десантника
     * Сравнивает десантников по id
     * @return результат по id
     */
    @Override
    public String toString(){
        return String.format("SpaceMarine{id=%d, name='%s', coords=%s, date=%s, health=%.2f, category=%s, " +
                "weapon=%s, melee=%s, chapter=%s}\",", id, name, coordinates, creationDate, health, category,
                weaponType, meleeWeapon, chapter);
    }
}
