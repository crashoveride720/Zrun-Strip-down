package com.baidu.p055ar;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.fg */
/* JADX INFO: loaded from: classes.dex */
public class C3127fg extends AbstractC3133fl {
    private static final String TAG = "fg";

    /* JADX INFO: renamed from: sA */
    private int f14864sA;

    /* JADX INFO: renamed from: so */
    private final Quaternion f14865so;

    /* JADX INFO: renamed from: sp */
    private int f14866sp;

    /* JADX INFO: renamed from: sq */
    private double f14867sq;

    /* JADX INFO: renamed from: sx */
    private Quaternion f14868sx;

    /* JADX INFO: renamed from: sy */
    private Quaternion f14869sy;

    /* JADX INFO: renamed from: sz */
    private boolean f14870sz;
    private long timestamp;

    public C3127fg(SensorManager sensorManager) {
        super(sensorManager);
        this.f14865so = new Quaternion();
        this.f14868sx = new Quaternion();
        this.f14869sy = new Quaternion();
        this.f14867sq = 0.0d;
        this.f14870sz = false;
        this.f14866sp = 0;
        this.f14903tn.add(sensorManager.getDefaultSensor(4));
        this.f14903tn.add(sensorManager.getDefaultSensor(11));
    }

    /* JADX INFO: renamed from: a */
    private void m13699a(Quaternion quaternion) {
        Quaternion quaternionM99605clone = quaternion.m99605clone();
        quaternionM99605clone.m13007w(-quaternionM99605clone.m13006w());
        synchronized (this.f14902tm) {
            try {
                this.f14905tp.copyVec4(quaternion);
                SensorManager.getRotationMatrixFromVector(this.f14904to.matrix, quaternionM99605clone.toArray());
                int i10 = this.f14866sp + 1;
                this.f14866sp = i10;
                if (i10 > 20) {
                    m13700dQ();
                    setChanged();
                    notifyObservers();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void getQuaternionFromVector(float[] fArr, float[] fArr2) {
        if (fArr2.length >= 4) {
            fArr[0] = fArr2[3];
        } else {
            float f10 = fArr2[0];
            float f11 = 1.0f - (f10 * f10);
            float f12 = fArr2[1];
            float f13 = f11 - (f12 * f12);
            float f14 = fArr2[2];
            float f15 = f13 - (f14 * f14);
            fArr[0] = f15;
            float fSqrt = LlmConfig.TEMPERATURE_MIN;
            if (f15 > LlmConfig.TEMPERATURE_MIN) {
                fSqrt = (float) Math.sqrt(f15);
            }
            fArr[0] = fSqrt;
        }
        fArr[1] = fArr2[0];
        fArr[2] = fArr2[1];
        fArr[3] = fArr2[2];
    }

    /* JADX INFO: renamed from: dQ */
    public void m13700dQ() {
        if (this.f14907tr) {
            AbstractC3133fl.m13723a(this.f14910tu.matrix, this.f14904to.matrix, this.f14908ts.matrix);
            return;
        }
        this.f14907tr = true;
        float[] fArr = this.f14904to.matrix;
        System.arraycopy(fArr, 0, this.f14908ts.matrix, 0, fArr.length);
        Matrix.setIdentityM(this.f14910tu.matrix, 0);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            if (sensorEvent.sensor.getType() == 4) {
                synchronized (this.f14900tk) {
                    try {
                        if (this.f14901tl.booleanValue()) {
                            long j10 = this.timestamp;
                            if (j10 != 0) {
                                float f10 = (sensorEvent.timestamp - j10) * 1.0E-9f;
                                float[] fArr = sensorEvent.values;
                                float f11 = fArr[0];
                                float f12 = fArr[1];
                                float f13 = fArr[2];
                                double dSqrt = Math.sqrt((f11 * f11) + (f12 * f12) + (f13 * f13));
                                this.f14867sq = dSqrt;
                                if (dSqrt > 0.10000000149011612d) {
                                    f11 = (float) (((double) f11) / dSqrt);
                                    f12 = (float) (((double) f12) / dSqrt);
                                    f13 = (float) (((double) f13) / dSqrt);
                                } else {
                                    this.f14867sq = 0.0d;
                                }
                                double d10 = (this.f14867sq * ((double) f10)) / 2.0d;
                                double dSin = Math.sin(d10);
                                double dCos = Math.cos(d10);
                                this.f14865so.setX((float) (((double) f11) * dSin));
                                this.f14865so.setY((float) (((double) f12) * dSin));
                                this.f14865so.setZ((float) (dSin * ((double) f13)));
                                this.f14865so.setW(-((float) dCos));
                                Quaternion quaternion = this.f14865so;
                                Quaternion quaternion2 = this.f14868sx;
                                quaternion.multiplyByQuat(quaternion2, quaternion2);
                                float fDotProduct = this.f14868sx.dotProduct(this.f14869sy);
                                if (Math.abs(fDotProduct) < LlmConfig.TEMPERATURE_MIN) {
                                    if (Math.abs(fDotProduct) < LlmConfig.TEMPERATURE_MIN) {
                                        this.f14864sA++;
                                    }
                                    m13699a(this.f14868sx);
                                } else {
                                    Quaternion quaternion3 = new Quaternion();
                                    this.f14868sx.slerp(this.f14869sy, quaternion3, (float) (this.f14867sq * 0.009999999776482582d));
                                    m13699a(quaternion3);
                                    this.f14868sx.copyVec4(quaternion3);
                                    this.f14864sA = 0;
                                }
                                if (this.f14864sA > 60) {
                                    String str = TAG;
                                    C3264kf.m14459c(str, "Rotation VectorPanic counter is bigger than threshold; this indicates a Gyroscope failure. Panic reset is imminent.");
                                    double d11 = this.f14867sq;
                                    if (d11 < 3.0d) {
                                        C3264kf.m14459c(str, "Rotation VectorPerforming Panic-reset. Resetting orientation to rotation-vector value.");
                                        m13699a(this.f14869sy);
                                        this.f14868sx.copyVec4(this.f14869sy);
                                        this.f14864sA = 0;
                                    } else {
                                        C3264kf.m14459c(str, "Rotation Vector".concat(String.format("Panic reset delayed due to ongoing motion (user is still shaking the device). Gyroscope Velocity: %.2f > 3", Double.valueOf(d11))));
                                    }
                                }
                            }
                            this.timestamp = sensorEvent.timestamp;
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return;
        }
        synchronized (this.f14900tk) {
            int i10 = 0;
            while (true) {
                try {
                    float[] fArr2 = sensorEvent.values;
                    if (i10 >= fArr2.length) {
                        float[] fArr3 = new float[4];
                        try {
                            SensorManager.getQuaternionFromVector(fArr3, fArr2);
                        } catch (Exception unused) {
                            getQuaternionFromVector(fArr3, sensorEvent.values);
                        }
                        this.f14869sy.setXYZW(fArr3[1], fArr3[2], fArr3[3], -fArr3[0]);
                        if (this.f14870sz) {
                            return;
                        }
                        this.f14868sx.set(this.f14869sy);
                        this.f14870sz = true;
                        return;
                    }
                    if (Float.isNaN(fArr2[i10])) {
                        this.f14901tl = Boolean.FALSE;
                        return;
                    }
                    i10++;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }
}
