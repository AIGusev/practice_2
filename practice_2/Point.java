package practice_2;

public class Point {

    int x;
    int y;

    public Point(int someX, int someY){
         x = someX;
         y = someY;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void print(){
        System.out.println("Координата Х = " + getX());
        System.out.println("Координата Y = " + getY());
    }
}
