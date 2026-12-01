package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class VideoDialInfoReturn {
    private int bgStateFlag;
    private int bgSupportFlag;
    private int height;
    private int width;

    public int getBgStateFlag() {
        return this.bgStateFlag;
    }

    public int getBgSupportFlag() {
        return this.bgSupportFlag;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public void setBgStateFlag(int i10) {
        this.bgStateFlag = i10;
    }

    public void setBgSupportFlag(int i10) {
        this.bgSupportFlag = i10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        return "VideoDialInfoReturn{width=" + this.width + ", height=" + this.height + ", bgSupportFlag=" + this.bgSupportFlag + ", bgStateFlag=" + this.bgStateFlag + '}';
    }
}
