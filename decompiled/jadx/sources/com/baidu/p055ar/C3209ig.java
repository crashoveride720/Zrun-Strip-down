package com.baidu.p055ar;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.baidu.ar.ig */
/* JADX INFO: loaded from: classes.dex */
public class C3209ig implements SensorEventListener {
    private Context mContext;

    /* JADX INFO: renamed from: sv */
    private SensorManager f15206sv;

    /* JADX INFO: renamed from: ys */
    private Sensor f15210ys;

    /* JADX INFO: renamed from: yt */
    private a f15211yt;

    /* JADX INFO: renamed from: yu */
    private boolean f15212yu = true;

    /* JADX INFO: renamed from: yv */
    private LinkedList<Double> f15213yv = new LinkedList<>();

    /* JADX INFO: renamed from: yw */
    private LinkedList<Float> f15214yw = new LinkedList<>();

    /* JADX INFO: renamed from: yx */
    private LinkedList<Float> f15215yx = new LinkedList<>();

    /* JADX INFO: renamed from: yy */
    private LinkedList<Float> f15216yy = new LinkedList<>();

    /* JADX INFO: renamed from: yz */
    private int f15217yz = 10;

    /* JADX INFO: renamed from: yA */
    private double f15207yA = 0.0d;

    /* JADX INFO: renamed from: yB */
    private boolean f15208yB = true;

    /* JADX INFO: renamed from: yC */
    private boolean f15209yC = false;

    /* JADX INFO: renamed from: com.baidu.ar.ig$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo14131b(float f10, float f11, float f12, float f13);

        void destroy();
    }

    public C3209ig(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: renamed from: Q */
    public void m14126Q(boolean z10) {
        this.f15212yu = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m14128a(LinkedList linkedList, double d10) {
        if (linkedList.size() >= this.f15217yz) {
            linkedList.poll();
        }
        linkedList.offer(Double.valueOf(d10));
    }

    /* JADX INFO: renamed from: b */
    public void m14130b(float f10, float f11, float f12) {
        a aVar;
        double dSqrt = Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12));
        if (dSqrt > this.f15207yA) {
            this.f15207yA = dSqrt;
        }
        C3264kf.m14461cj("max acc is : " + this.f15207yA);
        m14128a(this.f15213yv, dSqrt);
        m14129a((LinkedList) this.f15214yw, Math.abs(f10));
        m14129a((LinkedList) this.f15215yx, Math.abs(f11));
        m14129a((LinkedList) this.f15216yy, Math.abs(f12));
        if (this.f15213yv.size() == this.f15217yz) {
            float fFloatValue = LlmConfig.TEMPERATURE_MIN;
            double dDoubleValue = 0.0d;
            float fFloatValue2 = 0.0f;
            float fFloatValue3 = 0.0f;
            for (int i10 = 0; i10 < this.f15213yv.size(); i10++) {
                dDoubleValue += this.f15213yv.get(i10).doubleValue();
                fFloatValue3 += this.f15214yw.get(i10).floatValue();
                fFloatValue2 += this.f15215yx.get(i10).floatValue();
                fFloatValue += this.f15216yy.get(i10).floatValue();
            }
            int i11 = this.f15217yz;
            double d10 = dDoubleValue / ((double) i11);
            float f13 = i11;
            float f14 = fFloatValue3 / f13;
            float f15 = fFloatValue2 / f13;
            float f16 = fFloatValue / f13;
            boolean z10 = this.f15209yC;
            boolean z11 = this.f15208yB;
            if (z10) {
                if (!z11) {
                    if (d10 < 10.0d) {
                        this.f15208yB = true;
                        aVar = this.f15211yt;
                        if (aVar == null) {
                            return;
                        }
                        aVar.mo14131b(f14, f15, f16, (float) this.f15207yA);
                        this.f15207yA = 0.0d;
                    }
                    return;
                }
                if (d10 <= 10.0d) {
                    return;
                }
                this.f15208yB = false;
            }
            if (z11) {
                if (d10 <= 5.0d) {
                    return;
                }
                this.f15208yB = false;
            } else if (d10 < 5.0d) {
                this.f15208yB = true;
                aVar = this.f15211yt;
                if (aVar == null) {
                    return;
                }
                aVar.mo14131b(f14, f15, f16, (float) this.f15207yA);
                this.f15207yA = 0.0d;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f15212yu) {
            float[] fArr = sensorEvent.values;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            m14130b(f10, f11, f12);
            C3264kf.m14461cj("acc  x : " + f10 + " , y : " + f11 + ", z : " + f12);
        }
    }

    public void start() {
        SensorManager sensorManager;
        SensorManager sensorManager2 = (SensorManager) this.mContext.getSystemService(C11807bt.f67045ac);
        this.f15206sv = sensorManager2;
        if (sensorManager2 != null) {
            Sensor defaultSensor = sensorManager2.getDefaultSensor(10);
            this.f15210ys = defaultSensor;
            if (defaultSensor == null) {
                this.f15210ys = this.f15206sv.getDefaultSensor(1);
                this.f15209yC = true;
            }
        }
        Sensor sensor = this.f15210ys;
        if (sensor == null || (sensorManager = this.f15206sv) == null) {
            return;
        }
        sensorManager.registerListener(this, sensor, 1);
    }

    public void stop() {
        a aVar = this.f15211yt;
        if (aVar != null) {
            aVar.destroy();
            this.f15211yt = null;
        }
        SensorManager sensorManager = this.f15206sv;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.f15206sv = null;
        }
        this.f15209yC = false;
    }

    /* JADX INFO: renamed from: a */
    public void m14127a(a aVar) {
        this.f15211yt = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m14129a(LinkedList linkedList, float f10) {
        if (linkedList.size() >= this.f15217yz) {
            linkedList.poll();
        }
        linkedList.offer(Float.valueOf(f10));
    }
}
