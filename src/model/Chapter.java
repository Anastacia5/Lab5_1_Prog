package model;

/**Класс, представляющий главу (отделение) космических десантников*/
public class Chapter implements Comparable<Chapter> {
    /** Название главы. Не может быть null или пустым. */
    private String name;
    /** Название главы. Не может быть null или пустым. */
    private Long marinesCount;
    /**
     * Конструктор главы.
     * @param name название главы (не может быть null или пустым)
     * @param marinesCount количество десантников (должно быть от 1 до 1000)
     * @throws IllegalArgumentException если параметры не проходят валидацию
     */
    public Chapter(String name, Long marinesCount){
        setName(name);
        setMarinesCount(marinesCount);
    }
    /**
     * Возвращает название главы.
     * @return название главы
     */
    public String getName(){
        return name;
    }
    /**
     * Устанавливает название главы.
     * @param name название главы (не может быть null или пустым)
     * @throws IllegalArgumentException если name null или пустой
     */
    public void setName(String name){
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Имя главы не может быть null или пустым");
        }
        this.name = name;
    }
    /**
     * Возвращает количество десантников в главе.
     * @return количество десантников
     */
    public Long getMarinesCount(){
        return marinesCount;
    }
    /**
     * Устанавливает количество десантников в главе.
     * @param marinesCount количество десантников (от 1 до 1000)
     * @throws IllegalArgumentException если marinesCount null или вне диапазона
     */
    public void setMarinesCount(Long marinesCount){
        if (marinesCount == null){
            throw new IllegalArgumentException("marinesCount не может быть null");
        }
        if (marinesCount <= 0 || marinesCount > 1000){
            throw new IllegalArgumentException("marinesCount должно быть > 0 и <=1000");
        }
        this.marinesCount = marinesCount;
    }
    /**
     * Возвращает строковое представление главы.
     * @return строка вида "название(количество)"
     */
    @Override
    public String toString(){
        return name + "("+ marinesCount + ")";
    }
    /**
     * Сравнивает текущую главу с другой по названию.
     * @param other другая глава для сравнения
     * @return отрицательное число, если текущая глава меньше;
     * положительное, если больше;
     * 0, если названия равны;
     * 1, если other равен null
     */
    @Override
    public int compareTo(Chapter other){
        if (other == null) return 1;
        return this.name.compareTo(other.name);
    }
}
