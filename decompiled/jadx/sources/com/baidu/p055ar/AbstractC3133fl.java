package com.baidu.p055ar;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.baidu.p055ar.arplay.representation.Matrix;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;

/* JADX INFO: renamed from: com.baidu.ar.fl */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3133fl extends Observable implements SensorEventListener {
    private static final String TAG = "fl";

    /* JADX INFO: renamed from: sS */
    protected float[] f14899sS;

    /* JADX INFO: renamed from: tq */
    private SensorManager f14906tq;

    /* JADX INFO: renamed from: tk */
    protected Object f14900tk = new Object();

    /* JADX INFO: renamed from: tl */
    protected Boolean f14901tl = Boolean.TRUE;

    /* JADX INFO: renamed from: tm */
    protected final Object f14902tm = new Object();

    /* JADX INFO: renamed from: tn */
    protected List<Sensor> f14903tn = new ArrayList();

    /* JADX INFO: renamed from: tr */
    boolean f14907tr = false;

    /* JADX INFO: renamed from: to */
    protected final Matrixf4x4 f14904to = new Matrixf4x4();

    /* JADX INFO: renamed from: tp */
    protected final Quaternion f14905tp = new Quaternion();

    /* JADX INFO: renamed from: ts */
    protected final Matrixf4x4 f14908ts = new Matrixf4x4();

    /* JADX INFO: renamed from: tt */
    protected final Matrixf4x4 f14909tt = new Matrixf4x4();

    /* JADX INFO: renamed from: tu */
    protected final Matrixf4x4 f14910tu = new Matrixf4x4();

    public AbstractC3133fl(SensorManager sensorManager) {
        this.f14906tq = sensorManager;
        C3264kf.m14459c(TAG, "sensorList size " + String.valueOf(this.f14903tn.size()));
        if (this.f14903tn.size() > 120) {
            this.f14903tn.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13724a(float[] fArr, float[] fArr2) throws Throwable {
        float f10;
        float[] fArr3 = new float[4];
        float[] fArr4 = {1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        Matrix.multiplyMV(fArr3, fArr2, fArr4);
        if (Float.compare(fArr3[0], fArr4[0]) == 0 && Float.compare(fArr3[1], fArr4[1]) == 0 && Float.compare(fArr3[2], fArr4[2]) == 0) {
            return false;
        }
        float f11 = fArr3[0];
        float fAtan = LlmConfig.TEMPERATURE_MIN;
        int iCompare = Float.compare(f11, LlmConfig.TEMPERATURE_MIN);
        int iCompare2 = Float.compare(fArr3[1], LlmConfig.TEMPERATURE_MIN);
        if (iCompare == 0) {
            if (Float.compare(fArr3[1], 1.0f) != 0 && Float.compare(fArr3[1], -1.0f) == 0) {
                f10 = 180.0f;
            }
            C3264kf.m14459c(TAG, "orientation: outputV[0] = " + fArr3[0] + ", outputV[1] = " + fArr3[1] + ", angleZ = " + f10);
            Matrix.setIdentityM(fArr, 0);
            Matrix.rotateM(fArr, 0, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
            return true;
        }
        double d10 = fArr3[1] / fArr3[0];
        if (iCompare <= 0 || iCompare2 < 0) {
            fAtan = (iCompare <= 0 || iCompare2 >= 0) ? ((float) ((Math.atan(d10) * 180.0d) / 3.141592653589793d)) + 180.0f : 360.0f + ((float) ((Math.atan(d10) * 180.0d) / 3.141592653589793d));
        } else {
            fAtan = (float) ((Math.atan(d10) * 180.0d) / 3.141592653589793d);
        }
        f10 = fAtan;
        C3264kf.m14459c(TAG, "orientation: outputV[0] = " + fArr3[0] + ", outputV[1] = " + fArr3[1] + ", angleZ = " + f10);
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(fArr, 0, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m13725b(float[] fArr, float[] fArr2) {
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
    }

    /* JADX INFO: renamed from: dV */
    public float[] m13726dV() {
        return this.f14899sS;
    }

    /* JADX INFO: renamed from: ed */
    public boolean m13727ed() {
        Iterator<Sensor> it = this.f14903tn.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ee */
    public Matrixf4x4 m13728ee() {
        return this.f14910tu;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    public void release() {
        deleteObservers();
        Iterator<Sensor> it = this.f14903tn.iterator();
        while (it.hasNext()) {
            this.f14906tq.unregisterListener(this, it.next());
        }
        this.f14903tn.clear();
    }

    public void start() {
        Iterator<Sensor> it = this.f14903tn.iterator();
        while (it.hasNext()) {
            this.f14906tq.registerListener(this, it.next(), 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13723a(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        Matrix.invertM(fArr4, 0, fArr3, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr4, 0);
    }
}
