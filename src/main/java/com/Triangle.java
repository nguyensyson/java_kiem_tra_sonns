package com;

public class Triangle implements Shape {
    Point a,b,c;
    Triangle(Point a, Point b, Point c){ this.a=a; this.b=b; this.c=c; }
    double side(Point p1, Point p2){ return p1.distance(p2); }
    public double area(){ return Math.abs(a.x*(b.y-c.y)+b.x*(c.y-a.y)+c.x*(a.y-b.y))/2.0; }
    public double perimeter(){ return side(a,b)+side(b,c)+side(c,a); }
    public double distance(Point p){ return Math.min(a.distance(p), Math.min(b.distance(p), c.distance(p))); }
    public void move(double dx,double dy){ a.move(dx,dy); b.move(dx,dy); c.move(dx,dy);}
    public void rotate(double angleDeg){ Point o=getCenter(); Point.rotateAround(a,angleDeg,o); Point.rotateAround(b,angleDeg,o); Point.rotateAround(c,angleDeg,o);}
    public void zoom(double ratio){ Point o=getCenter(); Point.zoomAround(a,ratio,o); Point.zoomAround(b,ratio,o); Point.zoomAround(c,ratio,o);}
    public Point getCenter(){ return new Point((a.x+b.x+c.x)/3,(a.y+b.y+c.y)/3); }
    public String toString(){ return "Triangle{"+a+","+b+","+c+"}"; }
}