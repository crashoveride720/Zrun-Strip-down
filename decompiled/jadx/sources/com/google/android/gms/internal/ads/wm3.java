package com.google.android.gms.internal.ads;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: loaded from: classes4.dex */
public abstract class wm3 implements SensorEventListener {
    public wm3(String str, String str2) {
        vm3.m57023a();
        um3.m56635a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo48553a(SensorEvent sensorEvent);

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        mo48553a(sensorEvent);
    }
}
