package com.baidu.navisdk.util.logic;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.baidu.navisdk.comapi.base.AbstractC4541a;
import com.baidu.navisdk.comapi.geolocate.InterfaceC4555c;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.model.datastruct.C4920z;
import com.baidu.navisdk.util.common.LogUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.l */
/* JADX INFO: loaded from: classes3.dex */
public class C7370l extends AbstractC4541a {

    /* JADX INFO: renamed from: h */
    private static volatile C7370l f35181h;

    /* JADX INFO: renamed from: a */
    private SensorManager f35182a = null;

    /* JADX INFO: renamed from: b */
    private ArrayList<InterfaceC4555c> f35183b;

    /* JADX INFO: renamed from: c */
    private C4920z f35184c;

    /* JADX INFO: renamed from: d */
    private C4920z f35185d;

    /* JADX INFO: renamed from: e */
    private float[] f35186e;

    /* JADX INFO: renamed from: f */
    private boolean f35187f;

    /* JADX INFO: renamed from: g */
    private SensorEventListener f35188g;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.l$a */
    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr = (float[]) sensorEvent.values.clone();
            int type = sensorEvent.sensor.getType();
            if (type == 3) {
                synchronized (C7370l.this.f35185d) {
                    try {
                        if (C7370l.this.f35186e == null) {
                            return;
                        }
                        C7370l.this.f35185d.f23526a = C7370l.this.f35186e[0];
                        C7370l.this.f35185d.f23527b = C7370l.this.f35186e[1];
                        C7370l.this.f35185d.f23528c = C7370l.this.f35186e[2];
                        C7370l.this.f35185d.f23529d = fArr[0];
                        C7370l.this.f35185d.f23530e = -fArr[2];
                        C7370l.this.f35185d.f23531f = -fArr[1];
                        C7370l c7370l = C7370l.this;
                        c7370l.f35184c = c7370l.f35185d.m99651clone();
                        Iterator it = C7370l.this.f35183b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC4555c) it.next()).m20178a(C7370l.this.f35184c);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (type == 1) {
                C7370l.this.f35186e = (float[]) fArr.clone();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.l$b */
    public class b implements SensorEventListener {
        public b(C7370l c7370l) {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int i10;
            float[] fArr = (float[]) sensorEvent.values.clone();
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                i10 = 1;
            } else if (type != 2) {
                i10 = 4;
                if (type != 3) {
                    if (type != 4) {
                        if (type == 6) {
                            BNRoutePlaner.getInstance().m20346a(fArr[0]);
                        } else if (type == 9) {
                            i10 = 2;
                        }
                        i10 = 0;
                    } else {
                        i10 = 3;
                    }
                }
            } else {
                i10 = 5;
            }
            if (i10 != 0) {
                BNRouteGuider.getInstance().triggerRecordSensorData(fArr[0], fArr[1], fArr[2], i10);
            }
        }
    }

    private C7370l() {
        new ArrayList();
        this.f35183b = new ArrayList<>();
        this.f35184c = new C4920z();
        this.f35185d = new C4920z();
        this.f35186e = new float[3];
        this.f35187f = false;
        new a();
        this.f35188g = new b(this);
    }

    public static C7370l getInstance() {
        if (f35181h == null) {
            f35181h = new C7370l();
        }
        return f35181h;
    }

    /* JADX INFO: renamed from: a */
    public void m38780a(Context context) {
        try {
            if (this.f35182a == null) {
                this.f35182a = (SensorManager) context.getSystemService(C11807bt.f67045ac);
            }
            if (this.f35187f) {
                return;
            }
            LogUtil.m37974e("Location", "[SensorFinger] initSensorFinger");
            Sensor defaultSensor = this.f35182a.getDefaultSensor(6);
            if (defaultSensor != null) {
                this.f35182a.registerListener(this.f35188g, defaultSensor, 3);
            }
            this.f35187f = true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38779a() {
        try {
            if (this.f35182a == null || !this.f35187f) {
                return;
            }
            LogUtil.m37974e("Location", "[SensorFinger] uninitSensorFinger");
            this.f35182a.unregisterListener(this.f35188g);
            this.f35187f = false;
        } catch (Exception unused) {
        }
    }
}
