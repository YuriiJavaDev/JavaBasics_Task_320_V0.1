package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.Shape;
import com.yurii.pavlenko.graphics.shapes.Circle;
import com.yurii.pavlenko.graphics.shapes.Square;

/**
 * Simulates the core of a graphics editor.
 */
public class EditorCoreLauncherApp {

    public static void main(String[] args) {
        // We cannot do: Shape s = new Shape(); // This would cause a compile error!

        Shape[] canvas = {
                new Circle(),
                new Square()
        };

        for (Shape shape : canvas) {
            shape.draw();
        }
    }
}