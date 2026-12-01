package com.baidu.p055ar.face.algo;

/* JADX INFO: loaded from: classes.dex */
public class FAUFaceBox {
    float angle;
    float height;
    float width;

    /* JADX INFO: renamed from: x */
    float f14846x;

    /* JADX INFO: renamed from: y */
    float f14847y;

    public FAUFaceBox(float f10, float f11, float f12, float f13, float f14) {
        this.f14846x = f10;
        this.f14847y = f11;
        this.width = f12;
        this.height = f13;
        this.angle = f14;
    }

    public float getAngle() {
        return this.angle;
    }

    public float getHeight() {
        return this.height;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f14846x;
    }

    public float getY() {
        return this.f14847y;
    }

    public FAUFaceBox(float f10, float f11, float f12, float f13) {
        this.f14846x = f10;
        this.f14847y = f11;
        this.width = f12;
        this.height = f13;
    }
}
