package com.yurii.pavlenko.graphics.shapes;

import com.yurii.pavlenko.graphics.Shape;

/**
 * Concrete implementation of a Circle.
 */
public class Circle extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing a circle on the canvas.");
    }
}