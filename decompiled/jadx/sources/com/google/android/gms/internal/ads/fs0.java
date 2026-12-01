package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.WindowManager;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class fs0 extends wm3 {

    /* JADX INFO: renamed from: a */
    public final SensorManager f47717a;

    /* JADX INFO: renamed from: b */
    public final Object f47718b;

    /* JADX INFO: renamed from: c */
    public final Display f47719c;

    /* JADX INFO: renamed from: d */
    public final float[] f47720d;

    /* JADX INFO: renamed from: e */
    public final float[] f47721e;

    /* JADX INFO: renamed from: f */
    public float[] f47722f;

    /* JADX INFO: renamed from: g */
    public Handler f47723g;

    /* JADX INFO: renamed from: h */
    public es0 f47724h;

    public fs0(Context context) {
        super("OrientationMonitor", "ads");
        this.f47717a = (SensorManager) context.getSystemService(C11807bt.f67045ac);
        this.f47719c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        this.f47720d = new float[9];
        this.f47721e = new float[9];
        this.f47718b = new Object();
    }

    @Override // com.google.android.gms.internal.ads.wm3
    /* JADX INFO: renamed from: a */
    public final void mo48553a(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] == LlmConfig.TEMPERATURE_MIN && fArr[1] == LlmConfig.TEMPERATURE_MIN && fArr[2] == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        synchronized (this.f47718b) {
            try {
                if (this.f47722f == null) {
                    this.f47722f = new float[9];
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        float[] fArr2 = this.f47720d;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f47719c.getRotation();
        if (rotation == 1) {
            SensorManager.remapCoordinateSystem(fArr2, 2, 129, this.f47721e);
        } else if (rotation != 2) {
            float[] fArr3 = this.f47721e;
            if (rotation != 3) {
                System.arraycopy(fArr2, 0, fArr3, 0, 9);
            } else {
                SensorManager.remapCoordinateSystem(fArr2, 130, 1, fArr3);
            }
        } else {
            SensorManager.remapCoordinateSystem(fArr2, 129, 130, this.f47721e);
        }
        float[] fArr4 = this.f47721e;
        float f10 = fArr4[1];
        fArr4[1] = fArr4[3];
        fArr4[3] = f10;
        float f11 = fArr4[2];
        fArr4[2] = fArr4[6];
        fArr4[6] = f11;
        float f12 = fArr4[5];
        fArr4[5] = fArr4[7];
        fArr4[7] = f12;
        synchronized (this.f47718b) {
            System.arraycopy(fArr4, 0, this.f47722f, 0, 9);
        }
        es0 es0Var = this.f47724h;
        if (es0Var != null) {
            es0Var.mo48832k();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m49434b() {
        if (this.f47723g != null) {
            return;
        }
        SensorManager sensorManager = this.f47717a;
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        if (defaultSensor == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("No Sensor of TYPE_ROTATION_VECTOR");
            return;
        }
        HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
        handlerThread.start();
        tm3 tm3Var = new tm3(handlerThread.getLooper());
        this.f47723g = tm3Var;
        if (sensorManager.registerListener(this, defaultSensor, 0, tm3Var)) {
            return;
        }
        int i11 = C21183m1.f102850b;
        C0195o.m904c("SensorManager.registerListener failed.");
        m49435c();
    }

    /* JADX INFO: renamed from: c */
    public final void m49435c() {
        if (this.f47723g == null) {
            return;
        }
        this.f47717a.unregisterListener(this);
        this.f47723g.post(new ds0(this));
        this.f47723g = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m49436d(es0 es0Var) {
        this.f47724h = es0Var;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49437e(float[] fArr) {
        synchronized (this.f47718b) {
            try {
                float[] fArr2 = this.f47722f;
                if (fArr2 == null) {
                    return false;
                }
                System.arraycopy(fArr2, 0, fArr, 0, 9);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
