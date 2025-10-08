package com.netflix;

import java.util.ArrayList;

public class Catlist {
    ArrayList<Cat> catNames = new ArrayList<>();

    public Catlist() {
        Cat c1 = new Cat("Rocket");  // use constructor
        catNames.add(c1);
        Cat c2 = new Cat("Gilbert");    // second cat
        catNames.add(c2);// add to list
    }

    public void printCats() {
        for (Cat cat : catNames) {
            System.out.println(cat.getName());
        }
    }
}
