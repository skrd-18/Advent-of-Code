package org.example;

public abstract class Puzzle {
    public void readInput(){
        System.out.println("Reading input");
    }

    public abstract long solvePart1();
    public abstract long solvePart2();

    public void run(){
        this.readInput();
        System.out.println(solvePart1());
        System.out.println(solvePart2());
    }
}
