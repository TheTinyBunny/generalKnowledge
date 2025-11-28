public class Rectangle {

    float width;
    float height;

    public float area() {
        return width*height;
    }
    public float perimeter() {
        return 2*(width+height);
    }
    public String info() {
        return "длина = " + width + ", а высота равна " + height;
    }

    public Rectangle(float width, float height) {
        this.width = width;
        this.height = height;
    }
    public Rectangle() {

    }

}
