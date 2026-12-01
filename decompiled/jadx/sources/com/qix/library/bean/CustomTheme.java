package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class CustomTheme {
    private int customState;
    private int height;
    private int supportCustom;
    private int width;

    public int getCustomState() {
        return this.customState;
    }

    public int getHeight() {
        return this.height;
    }

    public int getSupportCustom() {
        return this.supportCustom;
    }

    public int getWidth() {
        return this.width;
    }

    public void setCustomState(int i10) {
        this.customState = i10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setSupportCustom(int i10) {
        this.supportCustom = i10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        return "CustomTheme{height=" + this.height + ", width=" + this.width + ", supportCustom=" + this.supportCustom + ", customState=" + this.customState + '}';
    }
}
