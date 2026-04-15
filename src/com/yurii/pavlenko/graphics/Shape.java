package com.yurii.pavlenko.graphics;

/**
 * Abstract base class. You cannot create an instance of "Shape" directly.
 * It serves only as a template for other shapes.
 */
public abstract class Shape {

    /**
     * Abstract method: has no body.
     * Every non-abstract child MUST implement this method.
     */
    public abstract void draw();
}