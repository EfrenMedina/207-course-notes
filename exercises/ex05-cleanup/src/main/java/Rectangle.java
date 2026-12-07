/**
 * A rectangle with a width and a height that can be scaled and compared by area.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a Rectangle with the given width and height.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width times the height
   */
  public double area() {
    return this.width * this.height;
  }

  /**
   * Scales the rectangle by multiplying its width and height by factor.
   *
   * @param factor the amount to multiply the width and height by
   */
  public void scale(double factor) {
    this.width = this.width * factor;
    this.height = this.height * factor;
  }

  /**
   * Reports whether this rectangle has a larger area than other.
   *
   * @param other the rectangle to compare with
   * @return true iff this rectangle's area is strictly larger than other's
   */
  public boolean isLargerThan(Rectangle other) {
    return this.area() > other.area();
  }
}
