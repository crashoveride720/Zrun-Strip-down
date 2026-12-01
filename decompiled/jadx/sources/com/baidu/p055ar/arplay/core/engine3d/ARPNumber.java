package com.baidu.p055ar.arplay.core.engine3d;

import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector3f;

/* JADX INFO: loaded from: classes.dex */
public class ARPNumber {
    private static native float[] nativeRotationBetweenVector(float f10, float f11, float f12, float f13, float f14, float f15);

    public static Quaternion rotationBetweenVector(Vector3f vector3f, Vector3f vector3f2) {
        float[] fArrNativeRotationBetweenVector = nativeRotationBetweenVector(vector3f.m13000x(), vector3f.m13002y(), vector3f.m13004z(), vector3f2.m13000x(), vector3f2.m13002y(), vector3f2.m13004z());
        if (fArrNativeRotationBetweenVector.length != 4) {
            return new Quaternion();
        }
        Quaternion quaternion = new Quaternion();
        quaternion.setXYZW(fArrNativeRotationBetweenVector[0], fArrNativeRotationBetweenVector[1], fArrNativeRotationBetweenVector[2], fArrNativeRotationBetweenVector[3]);
        return quaternion;
    }
}
