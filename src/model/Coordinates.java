package model;

/**
 * Класс представляющий координаты местоположения космического десантника
 * Координаты десантника.
 * Поле x должно быть больше -514 и не null.
 * Поле y не должно превышать 371.
 */
public class Coordinates {
    private Integer x;
    private long y;
    /**
     * Конструктор координат.
     *
     * @param x координата x (должна быть > -514)
     * @param y координата y (должна быть ≤ 371)
     * @throws IllegalArgumentException если x не проходит валидацию
     */
    public Coordinates (Integer x, long y){
        setX(x);
        setY(y);
    }
    /**
     * Возвращает координату x.
     *
     * @return координата x
     */
    public Integer getX(){
        return x;
    }
    /**
     * Устанавливает координату x.
     *
     * @param x координата x (должна быть > -514)
     * @throws IllegalArgumentException если x null или ≤ -514
     */
    public void setX(Integer x){
        if (x == null){
            throw new IllegalArgumentException("x не может быть null");
        }
        if (x <= -514){
            throw new IllegalArgumentException("x должно быть больше -514");
        }
        this.x = x;
    }
    /**
     * Возвращает координату y.
     *
     * @return координата y
     */
    public long getY(){
        return y;
    }
    /**
     * Устанавливает координату y.
     *
     * @param y координата y (должна быть ≤ 371)
     * @throws IllegalArgumentException если y > 371
     */
    public void setY(long y){
        if (y> 371) {
            throw new IllegalArgumentException("y не может превышать 371");
        }
        this.y = y;
    }
    @Override
    public String toString(){
        return"("+ x+","+y+")";
    }
}
