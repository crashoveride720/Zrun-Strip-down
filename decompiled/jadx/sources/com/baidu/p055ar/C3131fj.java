package com.baidu.p055ar;

import android.hardware.SensorManager;
import com.baidu.p055ar.arplay.representation.Matrix;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: renamed from: com.baidu.ar.fj */
/* JADX INFO: loaded from: classes.dex */
public class C3131fj implements Observer {
    private static final String TAG = "fj";

    /* JADX INFO: renamed from: sT */
    private static final float[] f14879sT = {-1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};

    /* JADX INFO: renamed from: sU */
    private static final float[] f14880sU = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: jz */
    private float[] f14881jz;

    /* JADX INFO: renamed from: sC */
    private C3132fk f14882sC;

    /* JADX INFO: renamed from: sR */
    private float f14883sR;

    /* JADX INFO: renamed from: sV */
    private AbstractC3133fl f14884sV;

    /* JADX INFO: renamed from: sW */
    private InterfaceC3129fi f14885sW;

    /* JADX INFO: renamed from: sX */
    private float[] f14886sX = new float[16];

    /* JADX INFO: renamed from: sY */
    private float f14887sY = -1.0f;

    /* JADX INFO: renamed from: sZ */
    private float f14888sZ = 10000.0f;

    /* JADX INFO: renamed from: ta */
    private boolean f14889ta = true;

    /* JADX INFO: renamed from: tb */
    private boolean f14890tb = false;

    /* JADX INFO: renamed from: tc */
    private float[] f14891tc = new float[4];

    /* JADX INFO: renamed from: td */
    private float[] f14892td = new float[16];

    public C3131fj() {
        float[] fArr = new float[16];
        this.f14881jz = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX INFO: renamed from: b */
    private void m13707b(float[] fArr) throws Throwable {
        Matrix.invertM(this.f14886sX, 0, fArr, 0);
        Matrix.multiplyMM(this.f14892td, 0, f14879sT, 0, this.f14886sX, 0);
        float fM13709d = m13709d(this.f14892td);
        this.f14887sY = fM13709d;
        if (fM13709d > LlmConfig.TEMPERATURE_MIN) {
            float fPow = (float) (Math.pow(1.13d, fM13709d) + 600.0d);
            this.f14888sZ = fPow;
            if (fPow > 15000.0f) {
                this.f14888sZ = 15000.0f;
            }
        }
        Matrix.multiplyMV(this.f14891tc, 0, this.f14892td, 0, new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -this.f14888sZ, 1.0f}, 0);
        float[] fArr2 = this.f14892td;
        float[] fArr3 = this.f14891tc;
        fArr2[12] = -fArr3[0];
        fArr2[13] = -fArr3[1];
        fArr2[14] = -fArr3[2];
        Matrix.invertM(this.f14886sX, 0, fArr2, 0);
        float fM13708c = m13708c(this.f14891tc);
        this.f14883sR = fM13708c;
        Matrix.rotateM(this.f14886sX, 0, fM13708c, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
    }

    /* JADX INFO: renamed from: c */
    private float m13708c(float[] fArr) {
        float f10 = -fArr[0];
        float f11 = -fArr[1];
        if (f11 == LlmConfig.TEMPERATURE_MIN && f10 < LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (f11 == LlmConfig.TEMPERATURE_MIN && f10 > LlmConfig.TEMPERATURE_MIN) {
            return 180.0f;
        }
        if (f10 == LlmConfig.TEMPERATURE_MIN && f11 < LlmConfig.TEMPERATURE_MIN) {
            return 90.0f;
        }
        if (f10 == LlmConfig.TEMPERATURE_MIN && f11 > LlmConfig.TEMPERATURE_MIN) {
            return 270.0f;
        }
        float fAtan = (float) ((Math.atan(Math.abs(f11) / Math.abs(f10)) / 3.141592653589793d) * 180.0d);
        if (f10 > LlmConfig.TEMPERATURE_MIN && f11 < LlmConfig.TEMPERATURE_MIN) {
            fAtan = 180.0f - fAtan;
        }
        if (f10 > LlmConfig.TEMPERATURE_MIN && f11 > LlmConfig.TEMPERATURE_MIN) {
            fAtan += 180.0f;
        }
        return (f10 >= LlmConfig.TEMPERATURE_MIN || f11 <= LlmConfig.TEMPERATURE_MIN) ? fAtan : 360.0f - fAtan;
    }

    /* JADX INFO: renamed from: d */
    private float m13709d(float[] fArr) {
        Matrix.multiplyMV(this.f14891tc, 0, fArr, 0, f14880sU, 0);
        float[] fArr2 = this.f14891tc;
        if (fArr2[2] > LlmConfig.TEMPERATURE_MIN) {
            return -1.0f;
        }
        float f10 = fArr2[0];
        float f11 = fArr2[1];
        return 90.0f - ((float) ((Math.atan(Math.abs(this.f14891tc[2]) / ((float) Math.sqrt((f10 * f10) + (f11 * f11)))) / 3.141592653589793d) * 180.0d));
    }

    /* JADX INFO: renamed from: dW */
    private void m13710dW() {
        AbstractC3133fl abstractC3133fl = this.f14884sV;
        if (abstractC3133fl != null) {
            abstractC3133fl.release();
            this.f14884sV = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m13711a(SensorManager sensorManager, C3132fk c3132fk, InterfaceC3129fi interfaceC3129fi) {
        if (c3132fk == null) {
            return false;
        }
        this.f14882sC = c3132fk;
        this.f14885sW = interfaceC3129fi;
        if (c3132fk.m13715dX() == EnumC3124fd.RELATIVE && !this.f14882sC.m13717dZ()) {
            this.f14889ta = true;
        }
        try {
            if (this.f14884sV == null) {
                this.f14884sV = m13706a(this.f14882sC.m13715dX(), sensorManager);
            }
            if (!this.f14884sV.m13727ed()) {
                return false;
            }
            this.f14884sV.start();
            return true;
        } catch (Throwable th2) {
            C3264kf.m14458b(TAG, "IMUController start: " + th2.getMessage());
            return false;
        }
    }

    public void stop() {
        C3132fk c3132fk;
        if (this.f14884sV != null && (c3132fk = this.f14882sC) != null && c3132fk.m13715dX() == EnumC3124fd.RELATIVE && !this.f14890tb && this.f14882sC.m13717dZ()) {
            this.f14881jz = this.f14884sV.f14908ts.matrix;
            this.f14890tb = true;
        }
        try {
            m13710dW();
            this.f14885sW = null;
            this.f14882sC = null;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        try {
            if (this.f14882sC != null && this.f14885sW != null) {
                float[] fArr = this.f14884sV.m13728ee().matrix;
                if (this.f14882sC.m13719eb() || this.f14882sC.m13718ea()) {
                    m13707b(fArr);
                }
                float[] fArrM13726dV = this.f14884sV.m13726dV();
                C3128fh c3128fh = new C3128fh();
                if (this.f14882sC.m13718ea()) {
                    c3128fh.setMatrix(this.f14886sX);
                } else {
                    c3128fh.setMatrix(fArr);
                }
                c3128fh.m13702a(this.f14883sR);
                c3128fh.m13701B(this.f14882sC.m13716dY());
                c3128fh.m13703a(fArrM13726dV);
                this.f14885sW.onImuUpdate(c3128fh);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private AbstractC3133fl m13706a(EnumC3124fd enumC3124fd, SensorManager sensorManager) {
        AbstractC3133fl c3134fm;
        EnumC3124fd enumC3124fd2 = EnumC3124fd.RELATIVE;
        C3132fk c3132fk = this.f14882sC;
        if (enumC3124fd != enumC3124fd2) {
            c3134fm = c3132fk.m13720ec() ? new C3134fm(sensorManager) : new C3126ff(sensorManager);
        } else if (c3132fk.m13717dZ()) {
            c3134fm = new C3127fg(sensorManager);
            if (!this.f14889ta) {
                c3134fm.f14907tr = true;
                c3134fm.f14908ts.matrix = this.f14881jz;
            }
            this.f14889ta = false;
        } else {
            c3134fm = new C3123fc(sensorManager);
        }
        c3134fm.addObserver(this);
        return c3134fm;
    }
}
