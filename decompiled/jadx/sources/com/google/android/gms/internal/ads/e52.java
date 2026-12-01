package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class e52 extends wm3 {

    /* JADX INFO: renamed from: a */
    public final SensorManager f46757a;

    /* JADX INFO: renamed from: b */
    public final Sensor f46758b;

    /* JADX INFO: renamed from: c */
    public float f46759c;

    /* JADX INFO: renamed from: d */
    public Float f46760d;

    /* JADX INFO: renamed from: e */
    public long f46761e;

    /* JADX INFO: renamed from: f */
    public int f46762f;

    /* JADX INFO: renamed from: g */
    public boolean f46763g;

    /* JADX INFO: renamed from: h */
    public boolean f46764h;

    /* JADX INFO: renamed from: i */
    public d52 f46765i;

    /* JADX INFO: renamed from: j */
    public boolean f46766j;

    public e52(Context context) {
        super("FlickDetector", "ads");
        this.f46759c = LlmConfig.TEMPERATURE_MIN;
        this.f46760d = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        this.f46761e = C19070s.m92449o().mo89628b();
        this.f46762f = 0;
        this.f46763g = false;
        this.f46764h = false;
        this.f46765i = null;
        this.f46766j = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService(C11807bt.f67045ac);
        this.f46757a = sensorManager;
        if (sensorManager != null) {
            this.f46758b = sensorManager.getDefaultSensor(4);
        } else {
            this.f46758b = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.wm3
    /* JADX INFO: renamed from: a */
    public final void mo48553a(SensorEvent sensorEvent) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43565Ma)).booleanValue()) {
            long jMo89628b = C19070s.m92449o().mo89628b();
            if (this.f46761e + ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f43599Oa)).intValue()) < jMo89628b) {
                this.f46762f = 0;
                this.f46761e = jMo89628b;
                this.f46763g = false;
                this.f46764h = false;
                this.f46759c = this.f46760d.floatValue();
            }
            Float fValueOf = Float.valueOf(this.f46760d.floatValue() + (sensorEvent.values[1] * 4.0f));
            this.f46760d = fValueOf;
            float fFloatValue = fValueOf.floatValue();
            float f10 = this.f46759c;
            s30 s30Var = b40.f43582Na;
            float fFloatValue2 = f10 + ((Float) C19327a0.m93451c().m58502d(s30Var)).floatValue();
            Float f11 = this.f46760d;
            if (fFloatValue > fFloatValue2) {
                this.f46759c = f11.floatValue();
                this.f46764h = true;
            } else if (f11.floatValue() < this.f46759c - ((Float) C19327a0.m93451c().m58502d(s30Var)).floatValue()) {
                this.f46759c = this.f46760d.floatValue();
                this.f46763g = true;
            }
            if (this.f46760d.isInfinite()) {
                this.f46760d = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
                this.f46759c = LlmConfig.TEMPERATURE_MIN;
            }
            if (this.f46763g && this.f46764h) {
                C21183m1.m98902k("Flick detected.");
                this.f46761e = jMo89628b;
                int i10 = this.f46762f + 1;
                this.f46762f = i10;
                this.f46763g = false;
                this.f46764h = false;
                d52 d52Var = this.f46765i;
                if (d52Var != null) {
                    if (i10 == ((Integer) C19327a0.m93451c().m58502d(b40.f43616Pa)).intValue()) {
                        t52 t52Var = (t52) d52Var;
                        t52Var.m56005p(new r52(t52Var), s52.GESTURE);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m48554b(d52 d52Var) {
        this.f46765i = d52Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m48555c() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43565Ma)).booleanValue()) {
                    if (!this.f46766j && (sensorManager = this.f46757a) != null && (sensor = this.f46758b) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.f46766j = true;
                        C21183m1.m98902k("Listening for flick gestures.");
                    }
                    if (this.f46757a == null || this.f46758b == null) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m907f("Flick detection failed to initialize. Failed to obtain gyroscope.");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48556d() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (this.f46766j && (sensorManager = this.f46757a) != null && (sensor = this.f46758b) != null) {
                    sensorManager.unregisterListener(this, sensor);
                    this.f46766j = false;
                    C21183m1.m98902k("Stopped listening for flick gestures.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
