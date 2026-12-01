package com.baidu.p055ar.arplay.representation;

/* JADX INFO: loaded from: classes.dex */
public class EulerAngles {
    private float pitch;
    private float roll;
    private float yaw;

    public EulerAngles(float f10, float f11, float f12) {
        this.yaw = f10;
        this.pitch = f11;
        this.roll = f12;
    }

    public float getPitch() {
        return this.pitch;
    }

    public float getRoll() {
        return this.roll;
    }

    public float getYaw() {
        return this.yaw;
    }
}
