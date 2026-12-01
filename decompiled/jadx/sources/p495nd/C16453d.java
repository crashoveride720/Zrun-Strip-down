package p495nd;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: nd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16453d implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public final float[] f85860a = new float[16];

    /* JADX INFO: renamed from: b */
    public final float[] f85861b = new float[16];

    /* JADX INFO: renamed from: c */
    public final float[] f85862c = new float[16];

    /* JADX INFO: renamed from: d */
    public final float[] f85863d = new float[3];

    /* JADX INFO: renamed from: e */
    public final Display f85864e;

    /* JADX INFO: renamed from: f */
    public final a[] f85865f;

    /* JADX INFO: renamed from: g */
    public boolean f85866g;

    /* JADX INFO: renamed from: nd.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo82725a(float[] fArr, float f10);
    }

    public C16453d(Display display, a... aVarArr) {
        this.f85864e = display;
        this.f85865f = aVarArr;
    }

    /* JADX INFO: renamed from: e */
    public static void m82720e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: a */
    public final float m82721a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f85861b);
        SensorManager.getOrientation(this.f85861b, this.f85863d);
        return this.f85863d[2];
    }

    /* JADX INFO: renamed from: b */
    public final void m82722b(float[] fArr, float f10) {
        for (a aVar : this.f85865f) {
            aVar.mo82725a(fArr, f10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m82723c(float[] fArr) {
        if (!this.f85866g) {
            C16452c.m82715a(this.f85862c, fArr);
            this.f85866g = true;
        }
        float[] fArr2 = this.f85861b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f85861b, 0, this.f85862c, 0);
    }

    /* JADX INFO: renamed from: d */
    public final void m82724d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    C11759a0.m64510a();
                    return;
                }
                i11 = 130;
            }
            float[] fArr2 = this.f85861b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f85861b, i11, i12, fArr);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f85860a, sensorEvent.values);
        m82724d(this.f85860a, this.f85864e.getRotation());
        float fM82721a = m82721a(this.f85860a);
        m82720e(this.f85860a);
        m82723c(this.f85860a);
        m82722b(this.f85860a, fM82721a);
    }
}
