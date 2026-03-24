package model;

/**
 * Глава (отделение) космических десантников.
 * Поле name не может быть null и не пустой.
 * Поле marinesCount должно быть > 0 или <= 1000, не null.
 */
public class Chapter implements Comparable<Chapter> {
    private String name;
    private Long marinesCount;

    public Chapter(String name, Long marinesCount){
        setName(name);
        setMarinesCount(marinesCount);
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Имя главы не может быть null или пустым");
        }
        this.name = name;
    }
    public Long getMarinesCount(){
        return marinesCount;
    }
    public void setMarinesCount(Long marinesCount){
        if (marinesCount == null){
            throw new IllegalArgumentException("marinesCount не может быть null");
        }
        if (marinesCount <= 0 || marinesCount > 1000){
            throw new IllegalArgumentException("marinesCount должно быть > 0 и <=1000");
        }
        this.marinesCount = marinesCount;
    }
    @Override
    public String toString(){
        return name + "("+ marinesCount + ")";
    }
    @Override
    public int compareTo(Chapter other){
        if (other == null) return 1;
        return this.name.compareTo(other.name);
    }
}
