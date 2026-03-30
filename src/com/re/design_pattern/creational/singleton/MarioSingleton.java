package com.re.design_pattern.creational.singleton;

public class MarioSingleton {
    // Static variable reference of
    // single_instance of type Singleton
    private static MarioSingleton mario = null;

    // Declaring a message variable of type String
    public String marioName;
    public String marioColor;

    // Constructor
    // We will create private constructor
    // restricted to this class itself
    private MarioSingleton() {
        this.marioName = "Hùng";
        this.marioColor = "Quần Đỏ";
    }

    // static method to create instance of
    // MarioSingleton class
    public static MarioSingleton getInstance() {
        if (mario == null)
            mario = new MarioSingleton();
        return mario;
    }

    @Override
    public String toString() {
        return "MarioSingleton [marioName=" + marioName + ", marioColor=" + marioColor + "]";
    }
}
