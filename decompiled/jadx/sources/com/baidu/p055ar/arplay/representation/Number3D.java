package com.baidu.p055ar.arplay.representation;

import android.util.Log;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class Number3D {
    public static final int M00 = 0;
    public static final int M01 = 4;
    public static final int M02 = 8;
    public static final int M03 = 12;
    public static final int M10 = 1;
    public static final int M11 = 5;
    public static final int M12 = 9;
    public static final int M13 = 13;
    public static final int M20 = 2;
    public static final int M21 = 6;
    public static final int M22 = 10;
    public static final int M23 = 14;
    public static final int M30 = 3;
    public static final int M31 = 7;
    public static final int M32 = 11;
    public static final int M33 = 15;
    private static Number3D _temp = new Number3D();

    /* JADX INFO: renamed from: x */
    public float f14100x;

    /* JADX INFO: renamed from: y */
    public float f14101y;

    /* JADX INFO: renamed from: z */
    public float f14102z;

    /* JADX INFO: renamed from: com.baidu.ar.arplay.representation.Number3D$1 */
    public static /* synthetic */ class C29551 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$ar$arplay$representation$Number3D$Axis;

        static {
            int[] iArr = new int[Axis.values().length];
            $SwitchMap$com$baidu$ar$arplay$representation$Number3D$Axis = iArr;
            try {
                iArr[Axis.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$ar$arplay$representation$Number3D$Axis[Axis.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$baidu$ar$arplay$representation$Number3D$Axis[Axis.Z.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum Axis {
        X,
        Y,
        Z
    }

    public Number3D(String[] strArr) {
        if (strArr.length != 3) {
            Log.e(Number3D.class.getSimpleName(), "Number3D should be initialized with 3 values");
        }
        try {
            this.f14100x = Float.parseFloat(strArr[0]);
            this.f14101y = Float.parseFloat(strArr[1]);
            this.f14102z = Float.parseFloat(strArr[2]);
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    public static Number3D getAxisVector(Axis axis) {
        Number3D number3D = new Number3D();
        int i10 = C29551.$SwitchMap$com$baidu$ar$arplay$representation$Number3D$Axis[axis.ordinal()];
        if (i10 == 1) {
            number3D.setAll(1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            return number3D;
        }
        if (i10 == 2) {
            number3D.setAll(LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN);
            return number3D;
        }
        if (i10 != 3) {
            return number3D;
        }
        number3D.setAll(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        return number3D;
    }

    public static Number3D getUpVector() {
        return new Number3D(LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN);
    }

    public static Number3D lerp(Number3D number3D, Number3D number3D2, float f10) {
        Number3D number3D3 = new Number3D();
        float f11 = number3D.f14100x;
        number3D3.f14100x = f11 + ((number3D2.f14100x - f11) * f10);
        float f12 = number3D.f14101y;
        number3D3.f14101y = f12 + ((number3D2.f14101y - f12) * f10);
        float f13 = number3D.f14102z;
        number3D3.f14102z = f13 + ((number3D2.f14102z - f13) * f10);
        return number3D3;
    }

    public Number3D add(Number3D number3D) {
        this.f14100x += number3D.f14100x;
        this.f14101y += number3D.f14101y;
        this.f14102z += number3D.f14102z;
        return this;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Number3D m99604clone() {
        return new Number3D(this.f14100x, this.f14101y, this.f14102z);
    }

    public Number3D cross(Number3D number3D) {
        _temp.setAllFrom(this);
        float f10 = number3D.f14101y;
        Number3D number3D2 = _temp;
        float f11 = number3D2.f14102z;
        float f12 = number3D.f14102z;
        this.f14100x = (f10 * f11) - (number3D2.f14101y * f12);
        float f13 = number3D2.f14100x;
        float f14 = number3D.f14100x;
        this.f14101y = (f12 * f13) - (f11 * f14);
        this.f14102z = (f14 * number3D2.f14101y) - (number3D.f14101y * f13);
        return this;
    }

    public float distanceTo(Number3D number3D) {
        float f10 = this.f14100x - number3D.f14100x;
        float f11 = this.f14101y - number3D.f14101y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f14102z - number3D.f14102z;
        return (float) Math.sqrt(f12 + (f13 * f13));
    }

    public float dot(Number3D number3D) {
        return (this.f14100x * number3D.f14100x) + (this.f14101y * number3D.f14101y) + (this.f14102z * number3D.f14102z);
    }

    public boolean equals(Object obj) {
        Number3D number3D = obj instanceof Number3D ? (Number3D) obj : null;
        return number3D != null && number3D.f14100x == this.f14100x && number3D.f14101y == this.f14101y && number3D.f14102z == this.f14102z;
    }

    public String formatIntToString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append((int) this.f14100x);
        stringBuffer.append(", ");
        stringBuffer.append((int) this.f14101y);
        stringBuffer.append(", ");
        stringBuffer.append((int) this.f14102z);
        return stringBuffer.toString();
    }

    public Quaternion getRotationTo(Number3D number3D) {
        Quaternion quaternion = new Quaternion();
        normalize();
        number3D.normalize();
        float fDot = dot(this, number3D);
        if (fDot >= 1.0f) {
            quaternion.loadIdentityQuat();
        }
        if (fDot < -0.999999f) {
            Number3D number3DCross = cross(getAxisVector(Axis.X), this);
            if (number3DCross.length() == LlmConfig.TEMPERATURE_MIN) {
                number3DCross = cross(getAxisVector(Axis.Y), this);
            }
            number3DCross.normalize();
            quaternion.setAxisAngle(new Vector3f(number3DCross.f14100x, number3DCross.f14101y, number3DCross.f14102z), (float) Math.toDegrees(3.141592653589793d));
            return quaternion;
        }
        double dSqrt = Math.sqrt((fDot + 1.0f) * 2.0f);
        double d10 = 1.0d / dSqrt;
        Number3D number3DCross2 = cross(this, number3D);
        float[] fArr = quaternion.points;
        fArr[0] = (float) (((double) number3DCross2.f14100x) * d10);
        fArr[1] = (float) (((double) number3DCross2.f14101y) * d10);
        fArr[2] = (float) (((double) number3DCross2.f14102z) * d10);
        fArr[3] = (float) (dSqrt * 0.5d);
        quaternion.normalize();
        return quaternion;
    }

    public Number3D inverse() {
        return new Number3D(-this.f14100x, -this.f14101y, -this.f14102z);
    }

    public float length() {
        float f10 = this.f14100x;
        float f11 = this.f14101y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f14102z;
        return (float) Math.sqrt(f12 + (f13 * f13));
    }

    public void lerpSelf(Number3D number3D, Number3D number3D2, float f10) {
        float f11 = number3D.f14100x;
        this.f14100x = f11 + ((number3D2.f14100x - f11) * f10);
        float f12 = number3D.f14101y;
        this.f14101y = f12 + ((number3D2.f14101y - f12) * f10);
        float f13 = number3D.f14102z;
        this.f14102z = f13 + ((number3D2.f14102z - f13) * f10);
    }

    public void multiply(float[] fArr) {
        float f10 = this.f14100x;
        float f11 = this.f14101y;
        float f12 = this.f14102z;
        this.f14100x = (fArr[0] * f10) + (fArr[4] * f11) + (fArr[8] * f12) + fArr[12];
        this.f14101y = (fArr[1] * f10) + (fArr[5] * f11) + (fArr[9] * f12) + fArr[13];
        this.f14102z = (f10 * fArr[2]) + (f11 * fArr[6]) + (f12 * fArr[10]) + fArr[14];
    }

    public float normalize() {
        float f10 = this.f14100x;
        float f11 = this.f14101y;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f14102z;
        double dSqrt = Math.sqrt(f12 + (f13 * f13));
        if (dSqrt != 0.0d && dSqrt != 1.0d) {
            dSqrt = 1.0d / dSqrt;
            this.f14100x = (float) (((double) this.f14100x) * dSqrt);
            this.f14101y = (float) (((double) this.f14101y) * dSqrt);
            this.f14102z = (float) (((double) this.f14102z) * dSqrt);
        }
        return (float) dSqrt;
    }

    public void project(float[] fArr) {
        if (fArr == null || fArr.length <= 15) {
            return;
        }
        float f10 = this.f14100x;
        float f11 = fArr[3] * f10;
        float f12 = this.f14101y;
        float f13 = f11 + (fArr[7] * f12);
        float f14 = this.f14102z;
        float f15 = f13 + (fArr[11] * f14) + fArr[15];
        setAll(((((fArr[0] * f10) + (fArr[4] * f12)) + (fArr[8] * f14)) + fArr[12]) / f15, ((((fArr[1] * f10) + (fArr[5] * f12)) + (fArr[9] * f14)) + fArr[13]) / f15, ((((f10 * fArr[2]) + (f12 * fArr[6])) + (f14 * fArr[10])) + fArr[14]) / f15);
    }

    public void rotateX(float f10) {
        double d10 = f10;
        double dCos = Math.cos(d10);
        double dSin = Math.sin(d10);
        _temp.setAll(this.f14100x, this.f14101y, this.f14102z);
        Number3D number3D = _temp;
        double d11 = ((double) number3D.f14101y) * dCos;
        double d12 = number3D.f14102z;
        this.f14101y = (float) (d11 - (d12 * dSin));
        this.f14102z = (float) ((((double) number3D.f14101y) * dSin) + (d12 * dCos));
    }

    public void rotateY(float f10) {
        double d10 = f10;
        double dCos = Math.cos(d10);
        double dSin = Math.sin(d10);
        _temp.setAll(this.f14100x, this.f14101y, this.f14102z);
        Number3D number3D = _temp;
        double d11 = ((double) number3D.f14100x) * dCos;
        double d12 = number3D.f14102z;
        this.f14100x = (float) (d11 + (d12 * dSin));
        this.f14102z = (float) ((((double) number3D.f14100x) * (-dSin)) + (d12 * dCos));
    }

    public void rotateZ(float f10) {
        double d10 = f10;
        double dCos = Math.cos(d10);
        double dSin = Math.sin(d10);
        _temp.setAll(this.f14100x, this.f14101y, this.f14102z);
        Number3D number3D = _temp;
        double d11 = ((double) number3D.f14100x) * dCos;
        double d12 = number3D.f14101y;
        this.f14100x = (float) (d11 - (d12 * dSin));
        this.f14101y = (float) ((((double) number3D.f14100x) * dSin) + (d12 * dCos));
    }

    public void setAll(double d10, double d11, double d12) {
        this.f14100x = (float) d10;
        this.f14101y = (float) d11;
        this.f14102z = (float) d12;
    }

    public void setAllFrom(Number3D number3D) {
        this.f14100x = number3D.f14100x;
        this.f14101y = number3D.f14101y;
        this.f14102z = number3D.f14102z;
    }

    public Number3D subtract(Number3D number3D) {
        this.f14100x -= number3D.f14100x;
        this.f14101y -= number3D.f14101y;
        this.f14102z -= number3D.f14102z;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f14100x);
        stringBuffer.append(", ");
        stringBuffer.append(this.f14101y);
        stringBuffer.append(", ");
        stringBuffer.append(this.f14102z);
        return stringBuffer.toString();
    }

    public void setAll(float f10, float f11, float f12) {
        this.f14100x = f10;
        this.f14101y = f11;
        this.f14102z = f12;
    }

    public static float dot(Number3D number3D, Number3D number3D2) {
        return (number3D.f14100x * number3D2.f14100x) + (number3D.f14101y * number3D2.f14101y) + (number3D.f14102z * number3D2.f14102z);
    }

    public static Number3D subtract(Number3D number3D, Number3D number3D2) {
        return new Number3D(number3D.f14100x - number3D2.f14100x, number3D.f14101y - number3D2.f14101y, number3D.f14102z - number3D2.f14102z);
    }

    public Number3D add(float f10, float f11, float f12) {
        this.f14100x += f10;
        this.f14101y += f11;
        this.f14102z += f12;
        return this;
    }

    public static Number3D add(Number3D number3D, Number3D number3D2) {
        return new Number3D(number3D.f14100x + number3D2.f14100x, number3D.f14101y + number3D2.f14101y, number3D.f14102z + number3D2.f14102z);
    }

    public static Number3D cross(Number3D number3D, Number3D number3D2) {
        float f10 = number3D2.f14101y;
        float f11 = number3D.f14102z;
        float f12 = number3D2.f14102z;
        float f13 = number3D.f14101y;
        float f14 = number3D.f14100x;
        float f15 = number3D2.f14100x;
        return new Number3D((f10 * f11) - (f12 * f13), (f12 * f14) - (f11 * f15), (f15 * f13) - (f10 * f14));
    }

    public Number3D(double d10, double d11, double d12) {
        this.f14100x = (float) d10;
        this.f14101y = (float) d11;
        this.f14102z = (float) d12;
    }

    public Number3D(float f10, float f11, float f12) {
        this.f14100x = f10;
        this.f14101y = f11;
        this.f14102z = f12;
    }

    public Number3D(Number3D number3D) {
        this.f14100x = number3D.f14100x;
        this.f14101y = number3D.f14101y;
        this.f14102z = number3D.f14102z;
    }

    public Number3D() {
        this.f14100x = LlmConfig.TEMPERATURE_MIN;
        this.f14101y = LlmConfig.TEMPERATURE_MIN;
        this.f14102z = LlmConfig.TEMPERATURE_MIN;
    }

    public static Number3D multiply(Number3D number3D, float f10) {
        return new Number3D(number3D.f14100x * f10, number3D.f14101y * f10, number3D.f14102z * f10);
    }

    public static Number3D multiply(Number3D number3D, Number3D number3D2) {
        return new Number3D(number3D.f14100x * number3D2.f14100x, number3D.f14101y * number3D2.f14101y, number3D.f14102z * number3D2.f14102z);
    }

    public void multiply(Number3D number3D) {
        this.f14100x *= number3D.f14100x;
        this.f14101y *= number3D.f14101y;
        this.f14102z *= number3D.f14102z;
    }

    public Number3D multiply(float f10) {
        this.f14100x *= f10;
        this.f14101y *= f10;
        this.f14102z *= f10;
        return this;
    }
}
