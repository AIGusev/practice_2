package practice_2;

public class Rectangle {

    int width;
    int height;

    public Rectangle(int someWidth, int someHeight){
        width = someWidth;
        height = someHeight;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int calculateArea(){
        return width * height;
    }
}
