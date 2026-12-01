package com.baidu.p055ar.arplay.representation;

import com.zijun.voicelib.llm.LlmConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Vector4f extends Renderable implements Serializable {
    private static final long serialVersionUID = 1;
    protected float[] points;

    public Vector4f(Vector3f vector3f, float f10) {
        float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        this.points = fArr;
        fArr[0] = vector3f.m13000x();
        this.points[1] = vector3f.m13002y();
        this.points[2] = vector3f.m13004z();
        this.points[3] = f10;
    }

    public void add(Vector3f vector3f, float f10) {
        float[] fArr = this.points;
        fArr[0] = fArr[0] + vector3f.m13000x();
        float[] fArr2 = this.points;
        fArr2[1] = fArr2[1] + vector3f.m13002y();
        float[] fArr3 = this.points;
        fArr3[2] = fArr3[2] + vector3f.m13004z();
        float[] fArr4 = this.points;
        fArr4[3] = fArr4[3] + f10;
    }

    public boolean compareTo(Vector4f vector4f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector4f.points;
        return f10 == fArr2[0] && fArr[1] == fArr2[1] && fArr[2] == fArr2[2] && fArr[3] == fArr2[3];
    }

    public void copyFromV3f(Vector3f vector3f, float f10) {
        this.points[0] = vector3f.m13000x();
        this.points[1] = vector3f.m13002y();
        this.points[2] = vector3f.m13004z();
        this.points[3] = f10;
    }

    public void copyVec4(Vector4f vector4f) {
        float[] fArr = this.points;
        float[] fArr2 = vector4f.points;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[3];
    }

    public float dotProduct(Vector4f vector4f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector4f.points;
        return (f10 * fArr2[0]) + (fArr[1] * fArr2[1]) + (fArr[2] * fArr2[2]) + (fArr[3] * fArr2[3]);
    }

    public float getW() {
        return this.points[3];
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

    public void lerp(Vector4f vector4f, Vector4f vector4f2, float f10) {
        float[] fArr = vector4f2.points;
        float[] fArr2 = this.points;
        float f11 = 1.0f * f10;
        float f12 = fArr2[0] * f11;
        float[] fArr3 = vector4f.points;
        fArr[0] = f12 + (fArr3[0] * f10);
        fArr[1] = (fArr2[1] * f11) + (fArr3[1] * f10);
        fArr[2] = (fArr2[2] * f11) + (fArr3[2] * f10);
        fArr[3] = (fArr2[3] * f11) + (fArr3[3] * f10);
    }

    public void multiplyByScalar(float f10) {
        float[] fArr = this.points;
        fArr[0] = fArr[0] * f10;
        fArr[1] = fArr[1] * f10;
        fArr[2] = fArr[2] * f10;
        fArr[3] = fArr[3] * f10;
    }

    public void normalize() {
        float[] fArr = this.points;
        float f10 = fArr[3];
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        float f11 = fArr[0] / f10;
        fArr[0] = f11;
        float f12 = fArr[1] / f10;
        fArr[1] = f12;
        float f13 = fArr[2] / f10;
        fArr[2] = f13;
        double dSqrt = Math.sqrt((f11 * f11) + (f12 * f12) + (f13 * f13));
        float[] fArr2 = this.points;
        fArr2[0] = (float) (((double) fArr2[0]) / dSqrt);
        fArr2[1] = (float) (((double) fArr2[1]) / dSqrt);
        fArr2[2] = (float) (((double) fArr2[2]) / dSqrt);
    }

    public void setW(float f10) {
        this.points[3] = f10;
    }

    public void setX(float f10) {
        this.points[0] = f10;
    }

    public void setXYZW(float f10, float f11, float f12, float f13) {
        float[] fArr = this.points;
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
    }

    public void setY(float f10) {
        this.points[1] = f10;
    }

    public void setZ(float f10) {
        this.points[2] = f10;
    }

    public void subdivide(Vector4f vector4f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector4f.points;
        fArr[0] = f10 / fArr2[0];
        fArr[1] = fArr[1] / fArr2[1];
        fArr[2] = fArr[2] / fArr2[2];
        fArr[3] = fArr[3] / fArr2[3];
    }

    public void subtract(Vector4f vector4f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector4f.points;
        fArr[0] = f10 - fArr2[0];
        fArr[1] = fArr[1] - fArr2[1];
        fArr[2] = fArr[2] - fArr2[2];
        fArr[3] = fArr[3] - fArr2[3];
    }

    public float[] toArray() {
        return this.points;
    }

    public String toString() {
        return "X:" + this.points[0] + " Y:" + this.points[1] + " Z:" + this.points[2] + " W:" + this.points[3];
    }

    /* JADX INFO: renamed from: w */
    public float m13006w() {
        return this.points[3];
    }

    /* JADX INFO: renamed from: x */
    public float m13008x() {
        return this.points[0];
    }

    /* JADX INFO: renamed from: y */
    public float m13010y() {
        return this.points[1];
    }

    /* JADX INFO: renamed from: z */
    public float m13012z() {
        return this.points[2];
    }

    /* JADX INFO: renamed from: w */
    public void m13007w(float f10) {
        this.points[3] = f10;
    }

    /* JADX INFO: renamed from: x */
    public void m13009x(float f10) {
        this.points[0] = f10;
    }

    /* JADX INFO: renamed from: y */
    public void m13011y(float f10) {
        this.points[1] = f10;
    }

    /* JADX INFO: renamed from: z */
    public void m13013z(float f10) {
        this.points[2] = f10;
    }

    public void subtract(Vector4f vector4f, Vector4f vector4f2) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector4f.points;
        vector4f2.setXYZW(f10 - fArr2[0], fArr[1] - fArr2[1], fArr[2] - fArr2[2], fArr[3] - fArr2[3]);
    }

    public void add(Vector4f vector4f) {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float[] fArr2 = vector4f.points;
        fArr[0] = f10 + fArr2[0];
        fArr[1] = fArr[1] + fArr2[1];
        fArr[2] = fArr[2] + fArr2[2];
        fArr[3] = fArr[3] + fArr2[3];
    }

    public Vector4f(float f10, float f11, float f12, float f13) {
        float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        this.points = fArr;
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
    }

    public Vector4f() {
        float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        this.points = fArr;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
    }
}
