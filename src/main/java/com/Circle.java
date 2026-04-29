package com;

public class Circle implements Shape {
    Point center; double r;
    Circle(Point c, double r) { center = c; this.r = r; }
    public double area() { return Math.PI*r*r; }
    public double perimeter() { return 2*Math.PI*r; }
    public double distance(Point p) { return Math.abs(center.distance(p)-r); }
    public void move(double dx,double dy){ center.move(dx,dy);}
    public void rotate(double angleDeg) {}
    public void zoom(double ratio){ r*=ratio; }
    public Point getCenter(){ return center; }
    public String toString(){ return String.format("Circle{center=%s,r=%.2f}",center,r); }
}
