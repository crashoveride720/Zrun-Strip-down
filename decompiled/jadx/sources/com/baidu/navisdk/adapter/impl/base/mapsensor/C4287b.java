package com.baidu.navisdk.adapter.impl.base.mapsensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.mapsensor.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4287b implements SensorEventListener {

    /* JADX INFO: renamed from: n */
    private static C4287b f21078n;

    /* JADX INFO: renamed from: a */
    private Context f21079a;

    /* JADX INFO: renamed from: f */
    private SensorManager f21084f;

    /* JADX INFO: renamed from: g */
    private WindowManager f21085g;

    /* JADX INFO: renamed from: h */
    private Sensor f21086h;

    /* JADX INFO: renamed from: i */
    private boolean f21087i;

    /* JADX INFO: renamed from: k */
    private HandlerThread f21089k;

    /* JADX INFO: renamed from: l */
    private Handler f21090l;

    /* JADX INFO: renamed from: c */
    private int f21081c = -1;

    /* JADX INFO: renamed from: d */
    private float[] f21082d = new float[3];

    /* JADX INFO: renamed from: e */
    private float[] f21083e = new float[9];

    /* JADX INFO: renamed from: j */
    private Object f21088j = new Object();

    /* JADX INFO: renamed from: m */
    private c f21091m = null;

    /* JADX INFO: renamed from: b */
    private C4286a f21080b = new C4286a();

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.mapsensor.b$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4287b.this.m18876f();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.mapsensor.b$b */
    public interface b {
        void onSensorChanged(int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.mapsensor.b$c */
    public interface c extends b {
        void onSensorChanged(int i10, float[] fArr);
    }

    public C4287b(Context context) {
        this.f21084f = null;
        this.f21085g = null;
        this.f21086h = null;
        this.f21079a = context;
        try {
            Context context2 = this.f21079a;
            if (context2 != null) {
                this.f21084f = (SensorManager) context2.getSystemService(C11807bt.f67045ac);
                this.f21085g = (WindowManager) this.f21079a.getSystemService("window");
                this.f21086h = this.f21084f.getDefaultSensor(11);
            } else {
                this.f21084f = null;
                this.f21086h = null;
                this.f21085g = null;
            }
        } catch (Exception unused) {
            this.f21084f = null;
            this.f21086h = null;
            this.f21085g = null;
        }
        this.f21087i = false;
    }

    /* JADX INFO: renamed from: c */
    public static C4287b m18873c() {
        if (f21078n == null) {
            f21078n = new C4287b(C4665a.m20958c().m20959a());
        }
        return f21078n;
    }

    /* JADX INFO: renamed from: d */
    private boolean m18874d() {
        String str = Build.BRAND;
        if (str.equals("Huawei")) {
            String str2 = Build.MODEL;
            if (str2.equals("PE-TL10") || str2.equals("PE-CL00") || str2.equals("PE-TL00M") || str2.equals("PE-TL20") || str2.equals("PE-UL00")) {
                return true;
            }
        }
        return "Meizu".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: e */
    private boolean m18875e() {
        SensorManager sensorManager;
        try {
            sensorManager = (SensorManager) this.f21079a.getSystemService(C11807bt.f67045ac);
        } catch (Exception unused) {
            sensorManager = null;
        }
        boolean zRegisterListener = false;
        if (sensorManager == null) {
            return false;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(3);
        if (defaultSensor != null && defaultSensor2 != null && !m18874d()) {
            try {
                zRegisterListener = sensorManager.registerListener(this, defaultSensor, 1, this.f21090l);
            } catch (Exception unused2) {
            }
        }
        if (zRegisterListener || defaultSensor2 == null) {
            return zRegisterListener;
        }
        try {
            return sensorManager.registerListener(this, defaultSensor2, 1, this.f21090l);
        } catch (Exception unused3) {
            return zRegisterListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m18876f() {
        synchronized (this.f21088j) {
            try {
                if (this.f21087i) {
                    return true;
                }
                if (((SensorManager) this.f21079a.getSystemService(C11807bt.f67045ac)) == null) {
                    return false;
                }
                m18877g();
                boolean zM18875e = m18875e();
                this.f21087i = zM18875e;
                if (!zM18875e) {
                    this.f21089k.quit();
                }
                return this.f21087i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m18877g() {
        try {
            HandlerThread handlerThread = new HandlerThread("BMSensorThread");
            this.f21089k = handlerThread;
            handlerThread.start();
            this.f21090l = new Handler(this.f21089k.getLooper());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m18878h() {
        C4287b c4287b = f21078n;
        if (c4287b != null) {
            c4287b.m18879i();
            f21078n = null;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m18879i() {
        synchronized (this.f21088j) {
            try {
                HandlerThread handlerThread = this.f21089k;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                if (!this.f21087i) {
                    this.f21079a = null;
                    return;
                }
                SensorManager sensorManager = (SensorManager) this.f21079a.getSystemService(C11807bt.f67045ac);
                if (sensorManager == null) {
                    this.f21079a = null;
                    return;
                }
                Sensor defaultSensor = sensorManager.getDefaultSensor(3);
                Sensor defaultSensor2 = sensorManager.getDefaultSensor(11);
                if (defaultSensor == null && defaultSensor2 == null) {
                    this.f21079a = null;
                    return;
                }
                this.f21087i = false;
                try {
                    sensorManager.unregisterListener(this);
                    this.f21079a = null;
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18882b() {
        C7418c.m39119a().mo39126c(new a("BNSensorManager", null), new C7420e(99, 0));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int rotation;
        if ((sensorEvent.sensor.getType() == 3 || sensorEvent.sensor.getType() == 11) && this.f21084f != null) {
            int type = sensorEvent.sensor.getType();
            if (this.f21086h != null && 11 == type && 11 == type) {
                C4288c.m18884a(this.f21083e, sensorEvent.values);
                SensorManager.getOrientation(this.f21083e, this.f21082d);
            }
            WindowManager windowManager = this.f21085g;
            int degrees = 0;
            if (windowManager != null) {
                try {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    if (defaultDisplay != null) {
                        rotation = defaultDisplay.getRotation() * 90;
                    } else {
                        rotation = 0;
                    }
                } catch (Exception unused) {
                }
            } else {
                rotation = 0;
            }
            if (3 == type) {
                degrees = ((int) this.f21080b.m18871a(sensorEvent.values[0])) + rotation;
            } else if (type == 11) {
                float[] fArr = this.f21082d;
                degrees = ((((int) (rotation == 0 ? Math.toDegrees(fArr[0] - fArr[2]) : Math.toDegrees(fArr[0] - fArr[1]))) + rotation) + 360) % 360;
            }
            c cVar = this.f21091m;
            if (cVar != null) {
                cVar.onSensorChanged(degrees, sensorEvent.values);
            }
            if (Math.abs(this.f21081c - degrees) < 30) {
                degrees = (int) C4288c.m18883a(degrees, this.f21081c);
            }
            this.f21081c = degrees;
            c cVar2 = this.f21091m;
            if (cVar2 != null) {
                cVar2.onSensorChanged(degrees);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18881a(c cVar) {
        this.f21091m = cVar;
    }

    /* JADX INFO: renamed from: a */
    public int m18880a() {
        return this.f21081c;
    }
}
