package vg;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.umeng.analytics.pro.C11807bt;
import p308ei.C13377h;
import p308ei.C13378i;

/* JADX INFO: renamed from: vg.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C19503b implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public C13377h f97944a;

    /* JADX INFO: renamed from: b */
    public C13378i f97945b;

    /* JADX INFO: renamed from: c */
    public Sensor f97946c;

    /* JADX INFO: renamed from: d */
    public Context f97947d;

    /* JADX INFO: renamed from: e */
    public Handler f97948e = new Handler();

    public C19503b(Context context, C13377h c13377h, C13378i c13378i) {
        this.f97947d = context;
        this.f97944a = c13377h;
        this.f97945b = c13378i;
    }

    /* JADX INFO: renamed from: b */
    public final void m93686b(final boolean z10) {
        this.f97948e.post(new Runnable() { // from class: vg.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f97942a.f97944a.m71873t(z10);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m93687c() {
        if (this.f97945b.m71881d()) {
            SensorManager sensorManager = (SensorManager) this.f97947d.getSystemService(C11807bt.f67045ac);
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.f97946c = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m93688d() {
        if (this.f97946c != null) {
            ((SensorManager) this.f97947d.getSystemService(C11807bt.f67045ac)).unregisterListener(this);
            this.f97946c = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f10 = sensorEvent.values[0];
        if (this.f97944a != null) {
            if (f10 <= 45.0f) {
                m93686b(true);
            } else if (f10 >= 450.0f) {
                m93686b(false);
            }
        }
    }
}
