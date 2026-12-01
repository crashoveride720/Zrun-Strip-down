package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.C11807bt;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class x62 extends wm3 {

    /* JADX INFO: renamed from: a */
    public final Context f59566a;

    /* JADX INFO: renamed from: b */
    public SensorManager f59567b;

    /* JADX INFO: renamed from: c */
    public Sensor f59568c;

    /* JADX INFO: renamed from: d */
    public long f59569d;

    /* JADX INFO: renamed from: e */
    public int f59570e;

    /* JADX INFO: renamed from: f */
    public w62 f59571f;

    /* JADX INFO: renamed from: g */
    public boolean f59572g;

    public x62(Context context) {
        super("ShakeDetector", "ads");
        this.f59566a = context;
    }

    @Override // com.google.android.gms.internal.ads.wm3
    /* JADX INFO: renamed from: a */
    public final void mo48553a(SensorEvent sensorEvent) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43480Ha)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f10 = fArr[0] / 9.80665f;
            float f11 = fArr[1] / 9.80665f;
            float f12 = fArr[2] / 9.80665f;
            if (((float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12))) >= ((Float) C19327a0.m93451c().m58502d(b40.f43497Ia)).floatValue()) {
                long jMo89628b = C19070s.m92449o().mo89628b();
                if (this.f59569d + ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f43514Ja)).intValue()) <= jMo89628b) {
                    if (this.f59569d + ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f43531Ka)).intValue()) < jMo89628b) {
                        this.f59570e = 0;
                    }
                    C21183m1.m98902k("Shake detected.");
                    this.f59569d = jMo89628b;
                    int i10 = this.f59570e + 1;
                    this.f59570e = i10;
                    w62 w62Var = this.f59571f;
                    if (w62Var != null) {
                        if (i10 == ((Integer) C19327a0.m93451c().m58502d(b40.f43548La)).intValue()) {
                            t52 t52Var = (t52) w62Var;
                            t52Var.m56005p(new p52(t52Var), s52.GESTURE);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m57732b(w62 w62Var) {
        this.f59571f = w62Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m57733c() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43480Ha)).booleanValue()) {
                    if (this.f59567b == null) {
                        SensorManager sensorManager2 = (SensorManager) this.f59566a.getSystemService(C11807bt.f67045ac);
                        this.f59567b = sensorManager2;
                        if (sensorManager2 == null) {
                            int i10 = C21183m1.f102850b;
                            C0195o.m907f("Shake detection failed to initialize. Failed to obtain accelerometer.");
                            return;
                        }
                        this.f59568c = sensorManager2.getDefaultSensor(1);
                    }
                    if (!this.f59572g && (sensorManager = this.f59567b) != null && (sensor = this.f59568c) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.f59569d = C19070s.m92449o().mo89628b() - ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f43514Ja)).intValue());
                        this.f59572g = true;
                        C21183m1.m98902k("Listening for shake gestures.");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m57734d() {
        synchronized (this) {
            try {
                if (this.f59572g) {
                    SensorManager sensorManager = this.f59567b;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(this, this.f59568c);
                        C21183m1.m98902k("Stopped listening for shake gestures.");
                    }
                    this.f59572g = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
