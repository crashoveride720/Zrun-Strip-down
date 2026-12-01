package com.baidu.p055ar.arplay.representation;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class Vector3f extends Renderable {
    private static final long serialVersionUID = -4565578579900616220L;
    protected float[] points;

    public Vector3f(Vector4f vector4f) {
        this.points = new float[3];
        float fM13006w = vector4f.m13006w();
        float[] fArr = this.points;
        if (fM13006w != LlmConfig.TEMPERATURE_MIN) {
            fArr[0] = vector4f.m13008x() / vector4f.m13006w();
            this.points[1] = vector4f.m13010y() / vector4f.m13006w();
            this.points[2] = vector4f.m13012z() / vector4f.m13006w();
        } else {
            fArr[0] = vector4f.m13008x();
            this.points[1] = vector4f.m13010y();
            this.points[2] = vector4f.m13012z();
        }
    }

    public void add(Vector3f vector3f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector3f.points;
        fArr[0] = f10 + fArr2[0];
        fArr[1] = fArr[1] + fArr2[1];
        fArr[2] = fArr[2] + fArr2[2];
    }

    public void clone(Vector3f vector3f) {
        System.arraycopy(vector3f.points, 0, this.points, 0, 3);
    }

    public void crossProduct(Vector3f vector3f, Vector3f vector3f2) {
        float[] fArr = this.points;
        float f10 = fArr[1];
        float[] fArr2 = vector3f.points;
        vector3f2.setX((f10 * fArr2[2]) - (fArr[2] * fArr2[1]));
        float[] fArr3 = this.points;
        float f11 = fArr3[2];
        float[] fArr4 = vector3f.points;
        vector3f2.setY((f11 * fArr4[0]) - (fArr3[0] * fArr4[2]));
        float[] fArr5 = this.points;
        float f12 = fArr5[0];
        float[] fArr6 = vector3f.points;
        vector3f2.setZ((f12 * fArr6[1]) - (fArr5[1] * fArr6[0]));
    }

    public float dotProduct(Vector3f vector3f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector3f.points;
        return (f10 * fArr2[0]) + (fArr[1] * fArr2[1]) + (fArr[2] * fArr2[2]);
    }

    public float getLength() {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12));
    }

    public float getX() {
        return this.points[0];
    }

    public float getY() {
        return this.points[1];
    }

    public float getZ() {
        return this.points[2];
    }

    public void multiplyByScalar(float f10) {
        float[] fArr = this.points;
        fArr[0] = fArr[0] * f10;
        fArr[1] = fArr[1] * f10;
        fArr[2] = fArr[2] * f10;
    }

    public void normalize() {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        double dSqrt = Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12));
        float[] fArr2 = this.points;
        fArr2[0] = (float) (((double) fArr2[0]) / dSqrt);
        fArr2[1] = (float) (((double) fArr2[1]) / dSqrt);
        fArr2[2] = (float) (((double) fArr2[2]) / dSqrt);
    }

    public void setX(float f10) {
        this.points[0] = f10;
    }

    public void setXYZ(float f10, float f11, float f12) {
        float[] fArr = this.points;
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
    }

    public void setY(float f10) {
        this.points[1] = f10;
    }

    public void setZ(float f10) {
        this.points[2] = f10;
    }

    public void subtract(Vector3f vector3f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector3f.points;
        fArr[0] = f10 - fArr2[0];
        fArr[1] = fArr[1] - fArr2[1];
        fArr[2] = fArr[2] - fArr2[2];
    }

    public float[] toArray() {
        return this.points;
    }

    public String toString() {
        return "X:" + this.points[0] + " Y:" + this.points[1] + " Z:" + this.points[2];
    }

    /* JADX INFO: renamed from: x */
    public float m13000x() {
        return this.points[0];
    }

    /* JADX INFO: renamed from: y */
    public float m13002y() {
        return this.points[1];
    }

    /* JADX INFO: renamed from: z */
    public float m13004z() {
        return this.points[2];
    }

    /* JADX INFO: renamed from: x */
    public void m13001x(float f10) {
        this.points[0] = f10;
    }

    /* JADX INFO: renamed from: y */
    public void m13003y(float f10) {
        this.points[1] = f10;
    }

    /* JADX INFO: renamed from: z */
    public void m13005z(float f10) {
        this.points[2] = f10;
    }

    public void clone(float[] fArr) {
        System.arraycopy(fArr, 0, this.points, 0, 3);
    }

    public void add(float f10) {
        float[] fArr = this.points;
        fArr[0] = fArr[0] + f10;
        fArr[1] = fArr[1] + f10;
        fArr[2] = fArr[2] + f10;
    }

    public Vector3f crossProduct(Vector3f vector3f) {
        Vector3f vector3f2 = new Vector3f();
        crossProduct(vector3f, vector3f2);
        return vector3f2;
    }

    public Vector3f(float f10) {
        this.points = new float[]{f10, f10, f10};
    }

    public Vector3f(float f10, float f11, float f12) {
        this.points = new float[]{f10, f11, f12};
    }

    public Vector3f(Vector3f vector3f) {
        this.points = new float[]{fArr[0], fArr[1], fArr[2]};
        float[] fArr = vector3f.points;
    }

    public Vector3f() {
        this.points = new float[3];
    }
}
