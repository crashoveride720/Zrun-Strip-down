package com.baidu.p233vi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import com.umeng.analytics.pro.C11807bt;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VCompass {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"HandlerLeak"})
    private static final Handler f39518a = new HandlerC8150a();

    /* JADX INFO: renamed from: c */
    private float f39520c;

    /* JADX INFO: renamed from: b */
    private SensorManager f39519b = null;

    /* JADX INFO: renamed from: d */
    private float f39521d = 2.0f;

    /* JADX INFO: renamed from: e */
    private int f39522e = 0;

    /* JADX INFO: renamed from: f */
    private SensorEventListener f39523f = new C8151b();

    /* JADX INFO: renamed from: com.baidu.vi.VCompass$a */
    public static class HandlerC8150a extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            VCompass vCompass = (VCompass) message.obj;
            if (vCompass == null) {
                return;
            }
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                vCompass.f39519b.unregisterListener(vCompass.f39523f);
                return;
            }
            Context context = VIContext.getContext();
            if (vCompass.f39519b == null) {
                vCompass.f39519b = (SensorManager) context.getSystemService(C11807bt.f67045ac);
            }
            List<Sensor> sensorList = vCompass.f39519b.getSensorList(3);
            if (sensorList.size() > 0) {
                vCompass.f39519b.registerListener(vCompass.f39523f, sensorList.get(0), 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.vi.VCompass$b */
    public class C8151b implements SensorEventListener {
        public C8151b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() != 3) {
                return;
            }
            VCompass.this.updateCompass((int) VCompass.this.m43074a(sensorEvent.values[0]));
        }
    }

    /* JADX INFO: renamed from: a */
    private float m43075a(float f10, float f11, float f12) {
        float f13 = f10 - f11;
        if (f13 > 180.0f || f13 < -180.0f) {
            return f11;
        }
        return (f13 < (-f12) || f12 < f13) ? (f10 + f11) / 2.0f : f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void updateCompass(int i10);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m43074a(float f10) {
        float fM43075a = m43075a(this.f39520c, f10, this.f39521d);
        this.f39520c = fM43075a;
        return fM43075a;
    }
}
