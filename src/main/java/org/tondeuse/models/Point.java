package org.tondeuse.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Point {
    @Id @GeneratedValue
    private int id;
    private int x;
    private int y;

    public int getId() {
        return id;
    }

    public Point() {}

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
//
//    public Point(int id, int x, int y) {
//        this.id = id;
//        this.x = x;
//        this.y = y;
//    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setId(int id) {
        this.id = id;
    }
}
