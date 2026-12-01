package com.baidu.p055ar;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import com.baidu.p055ar.arplay.representation.Quaternion;

/* JADX INFO: renamed from: com.baidu.ar.fc */
/* JADX INFO: loaded from: classes.dex */
public class C3123fc extends AbstractC3133fl {
    private static final String TAG = "fc";

    /* JADX INFO: renamed from: so */
    private final Quaternion f14850so;

    /* JADX INFO: renamed from: sp */
    private int f14851sp;

    /* JADX INFO: renamed from: sq */
    private double f14852sq;
    private long timestamp;

    public C3123fc(SensorManager sensorManager) {
        super(sensorManager);
        this.f14850so = new Quaternion();
        this.f14851sp = 0;
        this.f14852sq = 0.0d;
        C3264kf.m14459c(TAG, "sensorList size " + String.valueOf(this.f14903tn.size()));
        if (this.f14903tn.size() > 120) {
            this.f14903tn.clear();
        }
        this.f14903tn.add(sensorManager.getDefaultSensor(4));
    }

    /* JADX INFO: renamed from: dQ */
    private void m13694dQ() {
        if (this.f14907tr) {
            AbstractC3133fl.m13723a(this.f14910tu.matrix, this.f14904to.matrix, this.f14908ts.matrix);
            return;
        }
        float[] fArr = this.f14904to.matrix;
        float[] fArr2 = this.f14908ts.matrix;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.setIdentityM(this.f14910tu.matrix, 0);
        this.f14907tr = true;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 4) {
            long j10 = this.timestamp;
            if (j10 != 0) {
                float f10 = (sensorEvent.timestamp - j10) * 1.0E-9f;
                float[] fArr = sensorEvent.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                double dSqrt = Math.sqrt((f11 * f11) + (f12 * f12) + (f13 * f13));
                this.f14852sq = dSqrt;
                if (dSqrt > 0.10000000149011612d) {
                    f11 = (float) (((double) f11) / dSqrt);
                    f12 = (float) (((double) f12) / dSqrt);
                    f13 = (float) (((double) f13) / dSqrt);
                }
                double d10 = (dSqrt * ((double) f10)) / 2.0d;
                double dSin = Math.sin(d10);
                double dCos = Math.cos(d10);
                this.f14850so.setX((float) (((double) f11) * dSin));
                this.f14850so.setY((float) (((double) f12) * dSin));
                this.f14850so.setZ((float) (dSin * ((double) f13)));
                this.f14850so.setW(-((float) dCos));
                synchronized (this.f14902tm) {
                    Quaternion quaternion = this.f14850so;
                    Quaternion quaternion2 = this.f14905tp;
                    quaternion.multiplyByQuat(quaternion2, quaternion2);
                }
                Quaternion quaternionM99605clone = this.f14905tp.m99605clone();
                quaternionM99605clone.m13007w(-quaternionM99605clone.m13006w());
                synchronized (this.f14902tm) {
                    SensorManager.getRotationMatrixFromVector(this.f14904to.matrix, quaternionM99605clone.toArray());
                }
            }
            this.timestamp = sensorEvent.timestamp;
            int i10 = this.f14851sp + 1;
            this.f14851sp = i10;
            if (i10 > 20) {
                m13694dQ();
                setChanged();
                notifyObservers();
            }
        }
    }
}
