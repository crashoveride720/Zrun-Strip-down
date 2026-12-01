package com.baidu.p055ar.arplay.representation;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class Quaternion extends Vector4f {
    private static final long serialVersionUID = -7148812599404359073L;
    Quaternion bufferQuaternion;
    private boolean dirty = false;
    private Matrixf4x4 matrix = new Matrixf4x4();

    public Quaternion() {
        loadIdentityQuat();
    }

    private void convertQuatToMatrix() {
        float[] fArr = this.points;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = f11 * f11 * 2.0f;
        float f15 = f12 * f12 * 2.0f;
        this.matrix.setX0((1.0f - f14) - f15);
        float f16 = f10 * f11 * 2.0f;
        float f17 = f13 * f12 * 2.0f;
        this.matrix.setX1(f16 + f17);
        float f18 = f10 * f12 * 2.0f;
        float f19 = f13 * f11 * 2.0f;
        this.matrix.setX2(f18 - f19);
        this.matrix.setX3(LlmConfig.TEMPERATURE_MIN);
        this.matrix.setY0(f16 - f17);
        float f20 = 1.0f - ((f10 * f10) * 2.0f);
        this.matrix.setY1(f20 - f15);
        float f21 = f11 * f12 * 2.0f;
        float f22 = f13 * f10 * 2.0f;
        this.matrix.setY2(f21 + f22);
        this.matrix.setY3(LlmConfig.TEMPERATURE_MIN);
        this.matrix.setZ0(f18 + f19);
        this.matrix.setZ1(f21 - f22);
        this.matrix.setZ2(f20 - f14);
        this.matrix.setZ3(LlmConfig.TEMPERATURE_MIN);
        this.matrix.setW0(LlmConfig.TEMPERATURE_MIN);
        this.matrix.setW1(LlmConfig.TEMPERATURE_MIN);
        this.matrix.setW2(LlmConfig.TEMPERATURE_MIN);
        this.matrix.setW3(1.0f);
    }

    private void generateQuaternionFromMatrix() {
        int[] iArr;
        float f10;
        float f11;
        float f12;
        float f13;
        float[] matrix = this.matrix.getMatrix();
        int size = this.matrix.size();
        Matrixf4x4 matrixf4x4 = this.matrix;
        if (size == 16) {
            iArr = matrixf4x4.isColumnMajor() ? Matrixf4x4.MAT_IND_COL_IN16_WITH3X3 : Matrixf4x4.MAT_IND_ROW_IN16_WITH3X3;
        } else {
            iArr = matrixf4x4.isColumnMajor() ? Matrixf4x4.MAT_IND_COL_IN9_WITH3X3 : Matrixf4x4.MAT_IND_ROW_IN9_WITH3X3;
        }
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        if (this.matrix.size() >= 9) {
            float f14 = matrix[i10];
            float f15 = matrix[i14];
            float f16 = matrix[i18];
            float f17 = f14 + f15 + f16;
            if (f17 > LlmConfig.TEMPERATURE_MIN) {
                float fSqrt = ((float) Math.sqrt(((double) f17) + 1.0d)) * 2.0f;
                f10 = 0.25f * fSqrt;
                f11 = (matrix[i17] - matrix[i15]) / fSqrt;
                f12 = (matrix[i12] - matrix[i16]) / fSqrt;
                f13 = (matrix[i13] - matrix[i11]) / fSqrt;
            } else if (f14 > f15 && f14 > f16) {
                float fSqrt2 = ((float) Math.sqrt(((((double) f14) + 1.0d) - ((double) f15)) - ((double) f16))) * 2.0f;
                f10 = (matrix[i17] - matrix[i15]) / fSqrt2;
                f11 = fSqrt2 * 0.25f;
                float f18 = (matrix[i11] + matrix[i13]) / fSqrt2;
                f13 = (matrix[i12] + matrix[i16]) / fSqrt2;
                f12 = f18;
            } else if (f15 > f16) {
                float fSqrt3 = ((float) Math.sqrt(((((double) f15) + 1.0d) - ((double) f14)) - ((double) f16))) * 2.0f;
                f10 = (matrix[i12] - matrix[i16]) / fSqrt3;
                f11 = (matrix[i11] + matrix[i13]) / fSqrt3;
                f12 = fSqrt3 * 0.25f;
                f13 = (matrix[i15] + matrix[i17]) / fSqrt3;
            } else {
                float fSqrt4 = ((float) Math.sqrt(((((double) f16) + 1.0d) - ((double) f14)) - ((double) f15))) * 2.0f;
                f10 = (matrix[i13] - matrix[i11]) / fSqrt4;
                f11 = (matrix[i12] + matrix[i16]) / fSqrt4;
                f12 = (matrix[i15] + matrix[i17]) / fSqrt4;
                f13 = fSqrt4 * 0.25f;
            }
            setX(f11);
            setY(f12);
            setZ(f13);
            setW(f10);
        }
    }

    public void addQuat(Quaternion quaternion, Quaternion quaternion2) {
        quaternion2.setX(getX() + quaternion.getX());
        quaternion2.setY(getY() + quaternion.getY());
        quaternion2.setZ(getZ() + quaternion.getZ());
        quaternion2.setW(getW() + quaternion.getW());
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Quaternion m99605clone() {
        Quaternion quaternion = new Quaternion();
        quaternion.copyVec4(this);
        return quaternion;
    }

    public void copyFromVec3(Vector3f vector3f, float f10) {
        copyFromV3f(vector3f, f10);
    }

    public Matrixf4x4 getMatrix4x4() {
        if (this.dirty) {
            convertQuatToMatrix();
            this.dirty = false;
        }
        return this.matrix;
    }

    public final void loadIdentityQuat() {
        this.dirty = true;
        setX(LlmConfig.TEMPERATURE_MIN);
        setY(LlmConfig.TEMPERATURE_MIN);
        setZ(LlmConfig.TEMPERATURE_MIN);
        setW(1.0f);
    }

    public void multiplyByQuat(Quaternion quaternion, Quaternion quaternion2) {
        Vector4f vector4f = new Vector4f();
        if (quaternion != quaternion2) {
            float[] fArr = quaternion2.points;
            float[] fArr2 = this.points;
            float f10 = fArr2[3];
            float[] fArr3 = quaternion.points;
            float f11 = f10 * fArr3[3];
            float f12 = fArr2[0];
            float f13 = fArr3[0];
            float f14 = fArr2[1];
            float f15 = fArr3[1];
            float f16 = fArr2[2];
            float f17 = fArr3[2];
            fArr[3] = ((f11 - (f12 * f13)) - (f14 * f15)) - (f16 * f17);
            float f18 = fArr2[3];
            float f19 = fArr3[3];
            fArr[0] = (((f13 * f18) + (f12 * f19)) + (f14 * f17)) - (f16 * f15);
            float f20 = fArr3[0];
            float f21 = fArr2[0];
            fArr[1] = (((f15 * f18) + (f14 * f19)) + (f16 * f20)) - (f21 * f17);
            fArr[2] = (((f18 * f17) + (f16 * f19)) + (f21 * fArr3[1])) - (fArr2[1] * f20);
            return;
        }
        float[] fArr4 = vector4f.points;
        float[] fArr5 = quaternion.points;
        float f22 = fArr5[0];
        fArr4[0] = f22;
        float f23 = fArr5[1];
        fArr4[1] = f23;
        float f24 = fArr5[2];
        fArr4[2] = f24;
        float f25 = fArr5[3];
        fArr4[3] = f25;
        float[] fArr6 = quaternion2.points;
        float[] fArr7 = this.points;
        float f26 = fArr7[3] * f25;
        float f27 = fArr7[0];
        float f28 = fArr7[1];
        float f29 = fArr7[2];
        fArr6[3] = ((f26 - (f27 * f22)) - (f28 * f23)) - (f29 * f24);
        float f30 = fArr7[3];
        float f31 = fArr4[3];
        fArr6[0] = (((f22 * f30) + (f27 * f31)) + (f28 * f24)) - (f29 * f23);
        float f32 = fArr4[0];
        float f33 = fArr7[0];
        fArr6[1] = (((f23 * f30) + (f28 * f31)) + (f29 * f32)) - (f33 * f24);
        fArr6[2] = (((f30 * f24) + (f29 * f31)) + (f33 * fArr4[1])) - (fArr7[1] * f32);
    }

    public void normalise() {
        this.dirty = true;
        float[] fArr = this.points;
        float f10 = fArr[3];
        float f11 = fArr[0];
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = fArr[1];
        float f14 = fArr[2];
        float fSqrt = (float) Math.sqrt(f12 + (f13 * f13) + (f14 * f14));
        float[] fArr2 = this.points;
        fArr2[3] = fArr2[3] / fSqrt;
        fArr2[0] = fArr2[0] / fSqrt;
        fArr2[1] = fArr2[1] / fSqrt;
        fArr2[2] = fArr2[2] / fSqrt;
    }

    @Override // com.baidu.p055ar.arplay.representation.Vector4f
    public void normalize() {
        normalise();
    }

    public void set(Quaternion quaternion) {
        this.dirty = true;
        copyVec4(quaternion);
    }

    public void setAxisAngle(Vector3f vector3f, float f10) {
        double d10 = f10 / 2.0f;
        float fSin = (float) Math.sin(Math.toRadians(d10));
        setX(vector3f.getX() * fSin);
        setY(vector3f.getY() * fSin);
        setZ(vector3f.getZ() * fSin);
        setW((float) Math.cos(Math.toRadians(d10)));
        this.dirty = true;
    }

    public void setAxisAngleRad(Vector3f vector3f, double d10) {
        setAxisAngle(vector3f, (float) Math.toDegrees(d10));
    }

    public void setColumnMajor(float[] fArr) {
        this.matrix.setMatrix(fArr);
        this.matrix.setColumnMajor(true);
        generateQuaternionFromMatrix();
    }

    public void setEulerAngle(float f10, float f11, float f12) {
        double radians = Math.toRadians(f12);
        double radians2 = Math.toRadians(f11);
        double radians3 = Math.toRadians(f10);
        double d10 = radians / 2.0d;
        double dCos = Math.cos(d10);
        double dSin = Math.sin(d10);
        double d11 = radians2 / 2.0d;
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double d12 = radians3 / 2.0d;
        double dCos3 = Math.cos(d12);
        double dSin3 = Math.sin(d12);
        double d13 = dCos * dCos2;
        double d14 = dSin * dSin2;
        setW((float) ((d13 * dCos3) - (d14 * dSin3)));
        setX((float) ((d13 * dSin3) + (d14 * dCos3)));
        double d15 = dSin * dCos2;
        double d16 = dCos * dSin2;
        setY((float) ((d15 * dCos3) + (d16 * dSin3)));
        setZ((float) ((d16 * dCos3) - (d15 * dSin3)));
        this.dirty = true;
    }

    public void setRowMajor(float[] fArr) {
        this.matrix.setMatrix(fArr);
        this.matrix.setColumnMajor(false);
        generateQuaternionFromMatrix();
    }

    public void slerp(Quaternion quaternion, Quaternion quaternion2, float f10) {
        float fDotProduct = dotProduct(quaternion);
        if (fDotProduct < LlmConfig.TEMPERATURE_MIN) {
            Quaternion quaternion3 = new Quaternion();
            fDotProduct = -fDotProduct;
            float[] fArr = quaternion3.points;
            float[] fArr2 = quaternion.points;
            fArr[0] = -fArr2[0];
            fArr[1] = -fArr2[1];
            fArr[2] = -fArr2[2];
            fArr[3] = -fArr2[3];
            quaternion = quaternion3;
        }
        if (Math.abs(fDotProduct) >= 1.0d) {
            float[] fArr3 = quaternion2.points;
            float[] fArr4 = this.points;
            fArr3[0] = fArr4[0];
            fArr3[1] = fArr4[1];
            fArr3[2] = fArr4[2];
            fArr3[3] = fArr4[3];
            return;
        }
        double dSqrt = Math.sqrt(1.0d - ((double) (fDotProduct * fDotProduct)));
        double dAcos = Math.acos(fDotProduct);
        double dSin = Math.sin(((double) (1.0f - f10)) * dAcos) / dSqrt;
        double dSin2 = Math.sin(((double) f10) * dAcos) / dSqrt;
        float[] fArr5 = quaternion2.points;
        float[] fArr6 = this.points;
        double d10 = ((double) fArr6[3]) * dSin;
        float[] fArr7 = quaternion.points;
        fArr5[3] = (float) (d10 + (((double) fArr7[3]) * dSin2));
        fArr5[0] = (float) ((((double) fArr6[0]) * dSin) + (((double) fArr7[0]) * dSin2));
        fArr5[1] = (float) ((((double) fArr6[1]) * dSin) + (((double) fArr7[1]) * dSin2));
        fArr5[2] = (float) ((((double) fArr6[2]) * dSin) + (((double) fArr7[2]) * dSin2));
    }

    public void subQuat(Quaternion quaternion, Quaternion quaternion2) {
        quaternion2.setX(getX() - quaternion.getX());
        quaternion2.setY(getY() - quaternion.getY());
        quaternion2.setZ(getZ() - quaternion.getZ());
        quaternion2.setW(getW() - quaternion.getW());
    }

    public void toAxisAngle(Vector4f vector4f) {
        float f10;
        float f11;
        float f12;
        if (getW() > 1.0f) {
            normalise();
        }
        float degrees = ((float) Math.toDegrees(Math.acos(getW()))) * 2.0f;
        float fSqrt = (float) Math.sqrt(1.0f - (getW() * getW()));
        double d10 = fSqrt;
        float[] fArr = this.points;
        if (d10 < 0.001d) {
            f11 = fArr[0];
            f12 = fArr[1];
            f10 = fArr[2];
        } else {
            float f13 = fArr[0] / fSqrt;
            float f14 = fArr[1] / fSqrt;
            f10 = fArr[2] / fSqrt;
            f11 = f13;
            f12 = f14;
        }
        float[] fArr2 = vector4f.points;
        fArr2[0] = f11;
        fArr2[1] = f12;
        fArr2[2] = f10;
        fArr2[3] = degrees;
    }

    public double[] toEulerAngles() {
        float w10 = this.points[1] * 2.0f * getW();
        float[] fArr = this.points;
        float f10 = fArr[0] * 2.0f;
        float f11 = fArr[2];
        double d10 = w10 - (f10 * f11);
        float f12 = fArr[1];
        double dAtan2 = Math.atan2(d10, (1.0f - ((f12 * f12) * 2.0f)) - ((f11 * f11) * 2.0f));
        float[] fArr2 = this.points;
        double dAsin = Math.asin((fArr2[0] * 2.0f * fArr2[1]) + (fArr2[2] * 2.0f * getW()));
        float w11 = this.points[0] * 2.0f * getW();
        float[] fArr3 = this.points;
        float f13 = fArr3[1] * 2.0f;
        float f14 = fArr3[2];
        double d11 = w11 - (f13 * f14);
        float f15 = fArr3[0];
        return new double[]{dAtan2, dAsin, Math.atan2(d11, (1.0f - ((f15 * f15) * 2.0f)) - ((f14 * f14) * 2.0f))};
    }

    @Override // com.baidu.p055ar.arplay.representation.Vector4f
    public String toString() {
        return "{X: " + getX() + ", Y:" + getY() + ", Z:" + getZ() + ", W:" + getW() + "}";
    }

    public void addQuat(Quaternion quaternion) {
        this.dirty = true;
        addQuat(quaternion, this);
    }

    public void subQuat(Quaternion quaternion) {
        this.dirty = true;
        subQuat(quaternion, this);
    }

    public void multiplyByQuat(Quaternion quaternion) {
        if (this.bufferQuaternion == null) {
            this.bufferQuaternion = new Quaternion();
        }
        this.dirty = true;
        this.bufferQuaternion.copyVec4(this);
        multiplyByQuat(quaternion, this.bufferQuaternion);
        copyVec4(this.bufferQuaternion);
    }
}
