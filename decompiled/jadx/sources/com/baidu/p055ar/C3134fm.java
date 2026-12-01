package com.baidu.p055ar;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* JADX INFO: renamed from: com.baidu.ar.fm */
/* JADX INFO: loaded from: classes.dex */
public class C3134fm extends C3126ff {

    /* JADX INFO: renamed from: tv */
    private float[] f14911tv;

    /* JADX INFO: renamed from: tw */
    private float[] f14912tw;

    public C3134fm(SensorManager sensorManager) {
        super(sensorManager);
        this.f14903tn.add(sensorManager.getDefaultSensor(9));
        this.f14903tn.add(sensorManager.getDefaultSensor(4));
        this.f14903tn.add(sensorManager.getDefaultSensor(11));
    }

    @Override // com.baidu.p055ar.C3126ff, android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        if (sensorEvent.sensor.getType() == 11 || sensorEvent.sensor.getType() == 4) {
            super.onSensorChanged(sensorEvent);
        } else if (sensorEvent.sensor.getType() == 2) {
            this.f14911tv = (float[]) sensorEvent.values.clone();
        } else if (sensorEvent.sensor.getType() == 9) {
            float[] fArr2 = (float[]) sensorEvent.values.clone();
            this.f14912tw = fArr2;
            this.f14899sS = fArr2;
        }
        float[] fArr3 = this.f14911tv;
        if (fArr3 == null || (fArr = this.f14912tw) == null) {
            return;
        }
        SensorManager.getRotationMatrix(this.f14904to.matrix, new float[16], fArr, fArr3);
        this.f14905tp.setRowMajor(this.f14904to.matrix);
    }
}
