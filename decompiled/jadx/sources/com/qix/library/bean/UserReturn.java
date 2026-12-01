package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class UserReturn {
    private int age;
    private int height;
    private int sex;
    private int stepSize;
    private int weight;

    public int getAge() {
        return this.age;
    }

    public int getHeight() {
        return this.height;
    }

    public int getSex() {
        return this.sex;
    }

    public int getStepSize() {
        return this.stepSize;
    }

    public int getWeight() {
        return this.weight;
    }

    public void setAge(int i10) {
        this.age = i10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setSex(int i10) {
        this.sex = i10;
    }

    public void setStepSize(int i10) {
        this.stepSize = i10;
    }

    public void setWeight(int i10) {
        this.weight = i10;
    }

    public String toString() {
        return "UserReturn{sex=" + this.sex + ", age=" + this.age + ", stepSize=" + this.stepSize + ", height=" + this.height + ", weight=" + this.weight + '}';
    }
}
