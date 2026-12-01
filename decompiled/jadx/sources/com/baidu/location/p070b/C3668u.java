package com.baidu.location.p070b;

import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.baidu.location.ServiceC3747f;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.location.b.u */
/* JADX INFO: loaded from: classes2.dex */
public class C3668u implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private float[] f17333a;

    /* JADX INFO: renamed from: b */
    private SensorManager f17334b;

    /* JADX INFO: renamed from: c */
    private float f17335c;

    /* JADX INFO: renamed from: d */
    private boolean f17336d;

    /* JADX INFO: renamed from: e */
    private boolean f17337e;

    /* JADX INFO: renamed from: f */
    private boolean f17338f;

    /* JADX INFO: renamed from: g */
    private boolean f17339g;

    /* JADX INFO: renamed from: com.baidu.location.b.u$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C3668u f17340a = new C3668u();
    }

    private C3668u() {
        this.f17336d = false;
        this.f17337e = false;
        this.f17338f = false;
        this.f17339g = false;
    }

    /* JADX INFO: renamed from: a */
    public static C3668u m16062a() {
        return a.f17340a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16064b() {
        Sensor defaultSensor;
        try {
            if (this.f17339g) {
                return;
            }
            if (this.f17336d || m16068f()) {
                if (this.f17334b == null) {
                    this.f17334b = (SensorManager) ServiceC3747f.getServiceContext().getSystemService(C11807bt.f67045ac);
                }
                SensorManager sensorManager = this.f17334b;
                if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(11)) != null && (this.f17336d || m16068f())) {
                    this.f17334b.registerListener(this, defaultSensor, 3);
                }
                this.f17339g = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m16065c() {
        try {
            if (this.f17339g) {
                if (m16068f()) {
                    return;
                }
                SensorManager sensorManager = this.f17334b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                    this.f17334b = null;
                }
                this.f17339g = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m16066d() {
        return this.f17336d;
    }

    /* JADX INFO: renamed from: e */
    public float m16067e() {
        return this.f17335c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m16068f() {
        return this.f17338f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    @SuppressLint({"NewApi"})
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f17333a = fArr;
        float[] fArr2 = new float[9];
        try {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = new float[3];
            SensorManager.getOrientation(fArr2, fArr3);
            float degrees = (float) Math.toDegrees(fArr3[0]);
            this.f17335c = degrees;
            if (degrees < LlmConfig.TEMPERATURE_MIN) {
                degrees += 360.0f;
            }
            this.f17335c = (float) Math.floor(degrees);
        } catch (Exception unused) {
            this.f17335c = LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16063a(boolean z10) {
        this.f17336d = z10;
    }
}
