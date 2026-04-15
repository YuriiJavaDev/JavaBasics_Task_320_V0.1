# Graphics Editor: The Power of Abstraction (JavaBasics_Task_320_V0.1)

## 📖 Description
Abstraction is the process of hiding the implementation details and showing only the functionality to the user. This project demonstrates the use of **Abstract Classes** and **Abstract Methods**. By marking the `Shape` class as `abstract`, we prevent the instantiation of a generic shape, as a "shape" without a specific form cannot be drawn. The abstract `draw()` method acts as a mandatory contract: every concrete subclass (like `Circle` or `Square`) must provide its own implementation of this method to be valid.

## 📋 Requirements Compliance
- **Abstract Foundation**: Defined the `Shape` class with the `abstract` keyword.
- **Mandatory Contract**: Declared an abstract `draw()` method without a body.
- **Subclass Implementation**: Created `Circle` and `Square` classes that implement the required `draw()` logic.
- **Polymorphic Execution**: Used a base type reference to trigger specific drawing behaviors.

## 🚀 Architectural Stack
- Java 8+ (Abstract Classes, Abstract Methods, Inheritance)

## 🏗️ Implementation Details
- **Shape**: The abstract blueprint for all visual elements.
- **Circle**: A concrete implementation of the drawing contract.
- **Square**: Another concrete implementation showing variety.
- **EditorCoreLauncherApp**: The entry point simulating the canvas rendering.

## 📋 Expected result
```text
Drawing a circle on the canvas.
Drawing a square on the canvas.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_320/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── EditorCoreLauncherApp.java
    │                 └── graphics/
    │                     ├── shapes/
    │                     │   ├── Circle.java
    │                     │   └── Square.java
    │                     └── Shape.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.Shape;
import com.yurii.pavlenko.graphics.shapes.Circle;
import com.yurii.pavlenko.graphics.shapes.Square;

public class EditorCoreLauncherApp {

    public static void main(String[] args) {

        Shape[] canvas = {
                new Circle(),
                new Square()
        };

        for (Shape shape : canvas) {
            shape.draw();
        }
    }
}
```
```java
package com.yurii.pavlenko.graphics;

public abstract class Shape {

    public abstract void draw();
}
```
```java
package com.yurii.pavlenko.graphics.shapes;

import com.yurii.pavlenko.graphics.Shape;

public class Circle extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing a circle on the canvas.");
    }
}
```
```java
package com.yurii.pavlenko.graphics.shapes;

import com.yurii.pavlenko.graphics.Shape;

public class Square extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing a square on the canvas.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
