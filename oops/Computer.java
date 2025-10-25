class Computer {
    String name;
    String color;
    String brand;
    int ram;
    int processor;

    Computer() {}

    Computer(String name, String color, String brand, int ram, int processor) {
        this.name = name;
        this.color = color;
        this.brand = brand;
        this.ram = ram;
        this.processor = processor;
    }

    Computer(Computer c) {
        this.name = c.name;
        this.color = c.color;
        this.brand = c.brand;
        this.ram = c.ram;
        this.processor = c.processor;
    }

    void display() {
        System.out.println("Computer [name=" + name + ", color=" + color + ", brand=" + brand 
            + ", ram=" + ram + ", processor=" + processor + "]");
    }
}

