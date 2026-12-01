package com.baidu.platform.comapi.wnplatform.p218k;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.platform.comapi.wnplatform.model.datastruct.C7836a;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.k.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7829c extends AbstractC7827a implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private Context f38147a;

    /* JADX INFO: renamed from: e */
    private SensorManager f38151e;

    /* JADX INFO: renamed from: f */
    private Sensor f38152f;

    /* JADX INFO: renamed from: g */
    private boolean f38153g;

    /* JADX INFO: renamed from: i */
    private Handler f38155i;

    /* JADX INFO: renamed from: q */
    private C7836a f38163q;

    /* JADX INFO: renamed from: r */
    private double f38164r;

    /* JADX INFO: renamed from: s */
    private double f38165s;

    /* JADX INFO: renamed from: t */
    private double f38166t;

    /* JADX INFO: renamed from: b */
    private int f38148b = -1;

    /* JADX INFO: renamed from: c */
    private float[] f38149c = new float[3];

    /* JADX INFO: renamed from: d */
    private float[] f38150d = new float[9];

    /* JADX INFO: renamed from: h */
    private Object f38154h = new Object();

    /* JADX INFO: renamed from: j */
    private ArrayList<InterfaceC7828b> f38156j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    private float[] f38157k = new float[3];

    /* JADX INFO: renamed from: l */
    private float[] f38158l = new float[3];

    /* JADX INFO: renamed from: m */
    private C7836a f38159m = new C7836a();

    /* JADX INFO: renamed from: n */
    private C7836a f38160n = new C7836a();

    /* JADX INFO: renamed from: o */
    private float[] f38161o = new float[9];

    /* JADX INFO: renamed from: p */
    private float[] f38162p = new float[3];

    public C7829c() {
        this.f38151e = null;
        this.f38152f = null;
        Context contextM42391a = C7866a.m42391a();
        this.f38147a = contextM42391a;
        try {
            SensorManager sensorManager = (SensorManager) contextM42391a.getSystemService(C11807bt.f67045ac);
            this.f38151e = sensorManager;
            this.f38152f = sensorManager.getDefaultSensor(11);
        } catch (Exception unused) {
            this.f38151e = null;
            this.f38152f = null;
        }
        this.f38153g = false;
    }

    /* JADX INFO: renamed from: a */
    private void m42167a(double d10, double d11, double d12) {
        double dAtan2;
        double d13;
        double d14;
        double radians = Math.toRadians(d10);
        double radians2 = 0.0d - Math.toRadians(d11);
        double radians3 = Math.toRadians(d12);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians2);
        double dSin2 = Math.sin(radians2);
        double dCos3 = Math.cos(radians3);
        double dSin3 = Math.sin(radians3);
        double d15 = dCos * dSin2;
        double[] dArr = {(dSin * dSin3) - (d15 * dCos3), (-dCos) * dCos2, (d15 * dSin3) + (dSin * dCos3), dCos2 * dCos3, -dSin2, (-dCos2) * dSin3, (dSin * dSin2 * dCos3) + (dCos * dSin3), dCos2 * dSin, ((-dSin) * dSin2 * dSin3) + (dCos * dCos3)};
        double d16 = dArr[3];
        if (d16 <= 0.9999d) {
            if (d16 < -0.9999d) {
                dAtan2 = Math.atan2(dArr[2], dArr[8]);
                d14 = -1.5707963267948966d;
            } else {
                dAtan2 = Math.atan2(-dArr[6], dArr[0]);
                double dAtan3 = Math.atan2(-dArr[5], dArr[4]);
                double dAsin = Math.asin(dArr[3]);
                if (Double.isNaN(dAsin)) {
                    d13 = dAtan3;
                    d14 = 0.0d;
                } else {
                    d13 = dAtan3;
                    d14 = dAsin;
                }
            }
            this.f38164r = (dAtan2 * 180.0d) / 3.141592653589793d;
            this.f38165s = (d14 * 180.0d) / 3.141592653589793d;
            this.f38166t = (d13 * 180.0d) / 3.141592653589793d;
        }
        dAtan2 = Math.atan2(dArr[2], dArr[8]);
        d14 = 1.5707963267948966d;
        d13 = 0.0d;
        this.f38164r = (dAtan2 * 180.0d) / 3.141592653589793d;
        this.f38165s = (d14 * 180.0d) / 3.141592653589793d;
        this.f38166t = (d13 * 180.0d) / 3.141592653589793d;
    }

    /* JADX INFO: renamed from: b */
    private C7836a m42169b(SensorEvent sensorEvent) {
        C7829c c7829c;
        WindowManager windowManager;
        Display defaultDisplay;
        int type = sensorEvent.sensor.getType();
        if (this.f38152f == null || 11 != type) {
            c7829c = this;
        } else {
            try {
                SensorManager.getRotationMatrixFromVector(this.f38150d, sensorEvent.values);
                SensorManager.getOrientation(this.f38150d, this.f38149c);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            try {
                windowManager = (WindowManager) this.f38147a.getSystemService("window");
            } catch (Exception unused) {
                windowManager = null;
            }
            if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                return null;
            }
            try {
                int rotation = defaultDisplay.getRotation() * 90;
                int degrees = 0;
                if (type == 11) {
                    float[] fArr = this.f38149c;
                    degrees = ((((int) (rotation == 0 ? Math.toDegrees(fArr[0] - fArr[2]) : Math.toDegrees(fArr[0] - fArr[1]))) + rotation) + 360) % 360;
                }
                this.f38148b = degrees;
                double d10 = degrees;
                c7829c = this;
                c7829c.m42167a(d10, Math.toDegrees(this.f38149c[1]), Math.toDegrees(this.f38149c[2]));
                C7836a c7836a = new C7836a();
                c7829c.f38163q = c7836a;
                c7836a.f38188d = d10;
                c7836a.f38189e = m42165a(c7829c.f38165s - 90.0d);
                C7836a c7836a2 = c7829c.f38163q;
                c7836a2.f38190f = 0.0d;
                c7836a2.f38191g = sensorEvent.accuracy;
                if (c7829c.f38155i != null) {
                    Message message = new Message();
                    message.what = 2;
                    message.obj = c7829c.f38163q;
                    c7829c.f38155i.sendMessage(message);
                }
            } catch (ArrayIndexOutOfBoundsException unused2) {
                return null;
            }
        }
        return c7829c.f38163q;
    }

    /* JADX INFO: renamed from: c */
    private boolean m42171c() {
        synchronized (this.f38154h) {
            try {
                if (this.f38153g) {
                    return true;
                }
                if (((SensorManager) this.f38147a.getSystemService(C11807bt.f67045ac)) == null) {
                    return false;
                }
                boolean zM42170b = m42170b();
                this.f38153g = zM42170b;
                return zM42170b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m42172e() {
        synchronized (this.f38154h) {
            try {
                if (this.f38153g) {
                    SensorManager sensorManager = (SensorManager) this.f38147a.getSystemService(C11807bt.f67045ac);
                    if (sensorManager == null) {
                        return;
                    }
                    this.f38153g = false;
                    try {
                        sensorManager.unregisterListener(this);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m42176d() {
        m42172e();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        Handler handler;
        if ((i10 == 1 || i10 == 0 || i10 == -1) && (handler = this.f38155i) != null) {
            handler.sendEmptyMessage(3);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        C7799a.m42017b("onSensorChanged acc:" + sensorEvent.accuracy);
        if (this.f38151e == null) {
            return;
        }
        C7836a c7836aM42169b = sensorEvent.sensor.getType() == 11 ? m42169b(sensorEvent) : (sensorEvent.sensor.getType() == 1 || sensorEvent.sensor.getType() == 2) ? m42166a(sensorEvent) : null;
        for (InterfaceC7828b interfaceC7828b : this.f38156j) {
            if (c7836aM42169b != null) {
                interfaceC7828b.mo16560a(c7836aM42169b);
            }
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return false;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m42176d();
    }

    /* JADX INFO: renamed from: b */
    private boolean m42170b() {
        SensorManager sensorManager;
        boolean zRegisterListener;
        try {
            sensorManager = (SensorManager) this.f38147a.getSystemService(C11807bt.f67045ac);
        } catch (Exception unused) {
            sensorManager = null;
        }
        if (sensorManager == null) {
            return false;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(1);
        Sensor defaultSensor3 = sensorManager.getDefaultSensor(2);
        if (defaultSensor != null) {
            try {
                zRegisterListener = sensorManager.registerListener(this, defaultSensor, 2);
            } catch (Exception unused2) {
                zRegisterListener = false;
            }
        } else {
            zRegisterListener = false;
        }
        if (!zRegisterListener && defaultSensor2 != null && defaultSensor3 != null) {
            try {
                return sensorManager.registerListener(this, defaultSensor2, 2) && sensorManager.registerListener(this, defaultSensor3, 2);
            } catch (Exception unused3) {
            }
        }
        return zRegisterListener;
    }

    /* JADX INFO: renamed from: b */
    public void m42175b(InterfaceC7828b interfaceC7828b) {
        this.f38156j.remove(interfaceC7828b);
    }

    /* JADX INFO: renamed from: a */
    public void m42173a(Context context, Handler handler) {
        m42171c();
        this.f38155i = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m42174a(InterfaceC7828b interfaceC7828b) {
        this.f38156j.add(interfaceC7828b);
    }

    /* JADX INFO: renamed from: a */
    private C7836a m42166a(SensorEvent sensorEvent) throws CloneNotSupportedException {
        C7836a c7836aClone;
        C7799a.m42014a("onSensorChanged type:" + sensorEvent.sensor.getType());
        sensorEvent.values.clone();
        int type = sensorEvent.sensor.getType();
        if (1 == type) {
            this.f38157k = m42168a((float[]) sensorEvent.values.clone(), this.f38157k);
        }
        if (2 == type) {
            this.f38158l = m42168a((float[]) sensorEvent.values.clone(), this.f38158l);
        }
        SensorManager.getRotationMatrix(this.f38161o, null, this.f38157k, this.f38158l);
        SensorManager.getOrientation(this.f38161o, this.f38162p);
        synchronized (this.f38160n) {
            C7836a c7836a = this.f38160n;
            float[] fArr = this.f38157k;
            c7836a.f38185a = fArr[0];
            c7836a.f38186b = fArr[1];
            c7836a.f38187c = fArr[2];
            float degrees = (float) Math.toDegrees(this.f38162p[0]);
            if (degrees < LlmConfig.TEMPERATURE_MIN && degrees > -180.0f) {
                degrees += 360.0f;
            }
            this.f38160n.f38188d = degrees;
            this.f38160n.f38189e = (float) Math.toDegrees(this.f38162p[1]);
            float degrees2 = (float) Math.toDegrees(this.f38162p[2]);
            C7836a c7836a2 = this.f38160n;
            c7836a2.f38190f = degrees2;
            c7836aClone = c7836a2.clone();
            this.f38159m = c7836aClone;
        }
        return c7836aClone;
    }

    /* JADX INFO: renamed from: a */
    private double m42165a(double d10) {
        return (((d10 + 90.0d) / 90.0d) * (-30.0d)) + d10;
    }

    /* JADX INFO: renamed from: a */
    private float[] m42168a(float[] fArr, float[] fArr2) {
        if (fArr2 == null || fArr == null) {
            return fArr;
        }
        int length = fArr2.length <= fArr.length ? fArr2.length : fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f10 = fArr2[i10];
            fArr2[i10] = f10 + ((fArr[i10] - f10) * 0.1f);
        }
        return fArr2;
    }
}
