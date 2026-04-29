package com;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random rd = new Random();
        ArrayList<Shape> shapes = new ArrayList<>();

        // Random shapes
        for (int i = 0; i < 2; i++) shapes.add(new Point(rd.nextInt(20), rd.nextInt(20)));
        for (int i = 0; i < 2; i++) shapes.add(new Line(new Point(rd.nextInt(20), rd.nextInt(20)), new Point(rd.nextInt(20), rd.nextInt(20))));
        for (int i = 0; i < 2; i++) shapes.add(new Circle(new Point(rd.nextInt(20), rd.nextInt(20)), 1 + rd.nextInt(10)));
        for (int i = 0; i < 2; i++) shapes.add(new Rectangle(new Point(0,0), new Point(4,0), new Point(4,3), new Point(0,3)));
        for (int i = 0; i < 2; i++) shapes.add(new Triangle(new Point(0,0), new Point(4,0), new Point(2,3)));

        System.out.println("=== DANH SACH HINH ===");
        for (Shape s : shapes) System.out.println(s);

        double totalArea = 0, totalPerimeter = 0;
        Shape max = shapes.get(0), min = shapes.get(0);
        for (Shape s : shapes) {
            totalArea += s.area();
            totalPerimeter += s.perimeter();
            if (s.area() > max.area()) max = s;
            if (s.area() < min.area()) min = s;
        }
        System.out.println("Tong dien tich: " + totalArea);
        System.out.println("Tong chu vi: " + totalPerimeter);
        System.out.println("Lon nhat: " + max);
        System.out.println("Nho nhat: " + min);

        System.out.println("=== Zoom x2 ===");
        for (Shape s : shapes) {
            s.zoom(2);
            System.out.println(s);
        }
    }
}