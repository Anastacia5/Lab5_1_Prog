package model;

import java.util.Date;
import java.util.logging.LogManager;

/**
 * Основной класс космического десантника.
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
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        if (id == null || id <=0){
            throw new IllegalArgumentException("id должен быть >0");
        }
        this.id= id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name не может быть пустым");
        }
        this.name= name;
    }
    public Coordinates getCoordinates(){
        return coordinates;
    }
    public void setCoordinates(Coordinates coordinates){
        if (coordinates == null){
            throw new IllegalArgumentException("coordinated не может быть null");
        }
        this.coordinates = coordinates;
    }
    public Date getCreationDate(){
        return creationDate;
    }
    public void setCreationDate(Date creationDate){
        if (creationDate == null){
            throw new IllegalArgumentException("creationDate не может быть null");
        }
        this.creationDate= creationDate;
    }
    public Float getHealth(){
        return health;
    }
    public void setHealth(Float health){
        if (health == null) {
            throw new IllegalArgumentException("health не может быть null");
        }
        if (health <= 0){
            throw new IllegalArgumentException("health должно быть >0");
        }
        this.health = health;
    }
    public AstartesCategory getCategory(){
        return category;
    }
    public void setCategory(AstartesCategory category){
        if (category == null){
            throw new IllegalArgumentException("category не может быть null");
        }
        this.category = category;
    }
    public Weapon getWeaponType(){
        return weaponType;
    }
    public void setWeaponType(Weapon weaponType){
        this.weaponType= weaponType;
    }
    public MeleeWeapon getMeleeWeapon(){
        return meleeWeapon;
    }
    public void setMeleeWeapon(MeleeWeapon meleeWeapon){
        this.meleeWeapon=meleeWeapon;
    }
    public Chapter getChapter(){
        return chapter;
    }
    public void setChapter(Chapter chapter){
        this.chapter =chapter;
    }
    @Override
    public String toString(){
        return String.format("SpaceMarine{id=%d, name='%s', coords=%s, date=%s, health=%.2f, category=%s, " +
                "weapon=%s, melee=%s, chapter=%s}\",", id, name, coordinates, creationDate, health, category,
                weaponType, meleeWeapon, chapter);
    }
}
