package com;

public class Point implements Shape {
    double x, y;
    Point(double x, double y) { this.x = x; this.y = y; }
    public double area() { return 0; }
    public double perimeter() { return 0; }
    public double distance(Point p) { return Math.hypot(x - p.x, y - p.y); }
    public void move(double dx, double dy) { x += dx; y += dy; }
    public void rotate(double angleDeg) { rotateAround(this, angleDeg, this); }
    public void zoom(double ratio) {}
    public Point getCenter() { return this; }
    static void rotateAround(Point p, double angleDeg, Point c) {
        double a = Math.toRadians(angleDeg);
        double nx = c.x + (p.x - c.x) * Math.cos(a) - (p.y - c.y) * Math.sin(a);
        double ny = c.y + (p.x - c.x) * Math.sin(a) + (p.y - c.y) * Math.cos(a);
        p.x = nx; p.y = ny;
    }
    static void zoomAround(Point p, double ratio, Point c) {
        p.x = c.x + (p.x - c.x) * ratio;
        p.y = c.y + (p.y - c.y) * ratio;
    }
    public String toString() { return String.format("Point(%.2f, %.2f)", x, y); }
}
