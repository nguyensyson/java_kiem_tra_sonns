package com;

public class Rectangle implements Shape {
    Point a,b,c,d;
    Rectangle(Point a, Point b, Point c, Point d){ this.a=a; this.b=b; this.c=c; this.d=d; }
    double side(Point p1, Point p2){ return p1.distance(p2); }
    public double area(){ return side(a,b)*side(b,c); }
    public double perimeter(){ return 2*(side(a,b)+side(b,c)); }
    public double distance(Point p){ return Math.min(Math.min(a.distance(p),b.distance(p)), Math.min(c.distance(p),d.distance(p))); }
    public void move(double dx,double dy){ a.move(dx,dy); b.move(dx,dy); c.move(dx,dy); d.move(dx,dy);}
    public void rotate(double angleDeg){ Point o=getCenter(); Point.rotateAround(a,angleDeg,o); Point.rotateAround(b,angleDeg,o); Point.rotateAround(c,angleDeg,o); Point.rotateAround(d,angleDeg,o);}
    public void zoom(double ratio){ Point o=getCenter(); Point.zoomAround(a,ratio,o); Point.zoomAround(b,ratio,o); Point.zoomAround(c,ratio,o); Point.zoomAround(d,ratio,o);}
    public Point getCenter(){ return new Point((a.x+c.x)/2,(a.y+c.y)/2); }
    public String toString(){ return "Rectangle{"+a+","+b+","+c+","+d+"}"; }
}

