package com.baidu.p055ar;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.nd */
/* JADX INFO: loaded from: classes.dex */
public class C3349nd implements SensorEventListener {

    /* JADX INFO: renamed from: Hg */
    private static C3349nd f15789Hg;

    /* JADX INFO: renamed from: Hh */
    private float f15790Hh = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: Hi */
    private float f15791Hi = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: Hj */
    private float f15792Hj = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: Hk */
    private InterfaceC3350ne f15793Hk;

    /* JADX INFO: renamed from: sv */
    private SensorManager f15794sv;

    private C3349nd() {
    }

    /* JADX INFO: renamed from: iM */
    public static synchronized C3349nd m14770iM() {
        try {
            if (f15789Hg == null) {
                f15789Hg = new C3349nd();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15789Hg;
    }

    /* JADX INFO: renamed from: a */
    public void m14771a(Context context, InterfaceC3350ne interfaceC3350ne) {
        Log.e("Accelerometer", "onStart");
        if (this.f15793Hk != null) {
            return;
        }
        if (this.f15794sv == null) {
            this.f15794sv = (SensorManager) context.getSystemService(C11807bt.f67045ac);
        }
        SensorManager sensorManager = this.f15794sv;
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), 3);
        this.f15793Hk = interfaceC3350ne;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            float f10 = fArr[0];
            this.f15790Hh = f10;
            float f11 = fArr[1];
            this.f15791Hi = f11;
            float f12 = fArr[2];
            this.f15792Hj = f12;
            this.f15793Hk.mo14772d(f10, f11, f12);
        }
    }

    public void onStop() {
        Log.e("Accelerometer", "onStop");
        SensorManager sensorManager = this.f15794sv;
        if (sensorManager == null) {
            return;
        }
        sensorManager.unregisterListener(this);
        this.f15793Hk = null;
        this.f15794sv = null;
    }
}
