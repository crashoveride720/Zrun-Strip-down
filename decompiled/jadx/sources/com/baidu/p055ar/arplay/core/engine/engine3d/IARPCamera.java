package com.baidu.p055ar.arplay.core.engine.engine3d;

/* JADX INFO: loaded from: classes.dex */
public interface IARPCamera extends IARPNode {
    float getFieldOfView();

    float[] getViewMatrix();

    float getZFar();

    float getZNear();

    void setFieldOfView(float f10);

    void setViewMatrix(float[] fArr);

    void setZFar(float f10);

    void setZNear(float f10);
}
