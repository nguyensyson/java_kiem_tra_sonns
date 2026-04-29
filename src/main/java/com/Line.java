package com;

public class Line implements Shape {
    Point a, b;
    Line(Point a, Point b) { this.a = a; this.b = b; }
    public double area() { return 0; }
    public double perimeter() { return a.distance(b); }
    public double distance(Point p) { return Math.min(a.distance(p), b.distance(p)); }
    public void move(double dx, double dy) { a.move(dx,dy); b.move(dx,dy); }
    public void rotate(double angleDeg) { Point c = getCenter(); Point.rotateAround(a, angleDeg, c); Point.rotateAround(b, angleDeg, c); }
    public void zoom(double ratio) { Point c = getCenter(); Point.zoomAround(a, ratio, c); Point.zoomAround(b, ratio, c); }
    public Point getCenter() { return new Point((a.x+b.x)/2, (a.y+b.y)/2); }
    public String toString() { return "Line{"+a+","+b+"}"; }
}
