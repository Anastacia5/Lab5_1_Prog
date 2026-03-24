package model;

/**
 * Координаты десантника.
 * Поле x должно быть больше -514 и не null.
 * Поле y не должно превышать 371.
 */
public class Coordinates {
    private Integer x;
    private long y;

    public Coordinates (Integer x, long y){
        setX(x);
        setY(y);
    }
    public Integer getX(){
        return x;
    }
    public void setX(Integer x){
        if (x == null){
            throw new IllegalArgumentException("x не может быть null");
        }
        if (x <= -514){
            throw new IllegalArgumentException("x должно быть больше -514");
        }
        this.x = x;
    }
    public long getY(){
        return y;
    }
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
