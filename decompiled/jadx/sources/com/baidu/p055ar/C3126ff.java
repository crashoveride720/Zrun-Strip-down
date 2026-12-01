package com.baidu.p055ar;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.ff */
/* JADX INFO: loaded from: classes.dex */
public class C3126ff extends AbstractC3133fl {
    private static final String TAG = "ff";

    /* JADX INFO: renamed from: sA */
    private int f14857sA;

    /* JADX INFO: renamed from: so */
    private final Quaternion f14858so;

    /* JADX INFO: renamed from: sp */
    private int f14859sp;

    /* JADX INFO: renamed from: sq */
    private double f14860sq;

    /* JADX INFO: renamed from: sx */
    private Quaternion f14861sx;

    /* JADX INFO: renamed from: sy */
    private Quaternion f14862sy;

    /* JADX INFO: renamed from: sz */
    private boolean f14863sz;
    private long timestamp;

    public C3126ff(SensorManager sensorManager) {
        super(sensorManager);
        this.f14858so = new Quaternion();
        this.f14861sx = new Quaternion();
        this.f14862sy = new Quaternion();
        this.f14860sq = 0.0d;
        this.f14863sz = false;
        this.f14859sp = 0;
        this.f14903tn.add(sensorManager.getDefaultSensor(4));
        this.f14903tn.add(sensorManager.getDefaultSensor(11));
    }

    /* JADX INFO: renamed from: a */
    private void m13696a(Quaternion quaternion) {
        Quaternion quaternionM99605clone = quaternion.m99605clone();
        quaternionM99605clone.m13007w(-quaternionM99605clone.m13006w());
        synchronized (this.f14902tm) {
            try {
                this.f14905tp.copyVec4(quaternion);
                SensorManager.getRotationMatrixFromVector(this.f14904to.matrix, quaternionM99605clone.toArray());
                m13698dQ();
                int i10 = this.f14859sp + 1;
                this.f14859sp = i10;
                if (i10 > 100 || !m13697dR()) {
                    setChanged();
                    notifyObservers();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: dR */
    private boolean m13697dR() {
        return ((double) Math.abs(1.0f - this.f14910tu.matrix[0])) < 0.001d && ((double) Math.abs(1.0f - this.f14910tu.matrix[5])) < 0.001d && ((double) Math.abs(1.0f - this.f14910tu.matrix[10])) < 0.001d && ((double) Math.abs(1.0f - this.f14910tu.matrix[15])) < 0.001d;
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
    public void m13698dQ() {
        if (this.f14907tr) {
            AbstractC3133fl.m13723a(this.f14909tt.matrix, this.f14904to.matrix, this.f14908ts.matrix);
            AbstractC3133fl.m13725b(this.f14910tu.matrix, this.f14909tt.matrix);
        } else if (AbstractC3133fl.m13724a(this.f14908ts.matrix, this.f14904to.matrix)) {
            this.f14907tr = true;
            AbstractC3133fl.m13723a(this.f14909tt.matrix, this.f14904to.matrix, this.f14908ts.matrix);
            AbstractC3133fl.m13725b(this.f14910tu.matrix, this.f14909tt.matrix);
        }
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
                                this.f14860sq = dSqrt;
                                if (dSqrt > 0.10000000149011612d) {
                                    f11 = (float) (((double) f11) / dSqrt);
                                    f12 = (float) (((double) f12) / dSqrt);
                                    f13 = (float) (((double) f13) / dSqrt);
                                } else {
                                    this.f14860sq = 0.0d;
                                }
                                double d10 = (this.f14860sq * ((double) f10)) / 2.0d;
                                double dSin = Math.sin(d10);
                                double dCos = Math.cos(d10);
                                this.f14858so.setX((float) (((double) f11) * dSin));
                                this.f14858so.setY((float) (((double) f12) * dSin));
                                this.f14858so.setZ((float) (dSin * ((double) f13)));
                                this.f14858so.setW(-((float) dCos));
                                Quaternion quaternion = this.f14858so;
                                Quaternion quaternion2 = this.f14861sx;
                                quaternion.multiplyByQuat(quaternion2, quaternion2);
                                float fDotProduct = this.f14861sx.dotProduct(this.f14862sy);
                                if (Math.abs(fDotProduct) < LlmConfig.TEMPERATURE_MIN) {
                                    if (Math.abs(fDotProduct) < LlmConfig.TEMPERATURE_MIN) {
                                        this.f14857sA++;
                                    }
                                    m13696a(this.f14861sx);
                                } else {
                                    Quaternion quaternion3 = new Quaternion();
                                    this.f14861sx.slerp(this.f14862sy, quaternion3, (float) (this.f14860sq * 0.009999999776482582d));
                                    m13696a(quaternion3);
                                    this.f14861sx.copyVec4(quaternion3);
                                    this.f14857sA = 0;
                                }
                                if (this.f14857sA > 60) {
                                    String str = TAG;
                                    C3264kf.m14459c(str, "Rotation VectorPanic counter is bigger than threshold; this indicates a Gyroscope failure. Panic reset is imminent.");
                                    double d11 = this.f14860sq;
                                    if (d11 < 3.0d) {
                                        C3264kf.m14459c(str, "Rotation VectorPerforming Panic-reset. Resetting orientation to rotation-vector value.");
                                        m13696a(this.f14862sy);
                                        this.f14861sx.copyVec4(this.f14862sy);
                                        this.f14857sA = 0;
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
                        this.f14862sy.setXYZW(fArr3[1], fArr3[2], fArr3[3], -fArr3[0]);
                        if (this.f14863sz) {
                            return;
                        }
                        this.f14861sx.set(this.f14862sy);
                        this.f14863sz = true;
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
