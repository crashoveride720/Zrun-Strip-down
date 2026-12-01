package p737xl;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.C11807bt;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p467lq.C15836a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: xl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C20207b {

    /* JADX INFO: renamed from: g */
    public static final a f99985g = new a(null);

    /* JADX INFO: renamed from: a */
    public final float f99986a;

    /* JADX INFO: renamed from: b */
    public SensorManager f99987b;

    /* JADX INFO: renamed from: c */
    public Sensor f99988c;

    /* JADX INFO: renamed from: e */
    public InterfaceC16571p<? super Long, ? super Float, C20221e0> f99990e;

    /* JADX INFO: renamed from: d */
    public long f99989d = -1;

    /* JADX INFO: renamed from: f */
    public final b f99991f = new b();

    /* JADX INFO: renamed from: xl.b$b */
    public static final class b implements SensorEventListener {
        public b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            sensorEvent.getClass();
            long j10 = (long) sensorEvent.values[0];
            long j11 = C20207b.this.f99989d;
            C20207b c20207b = C20207b.this;
            if (j11 < 0) {
                c20207b.f99989d = j10;
                C15836a.f84054a.m80962q("SportStepCounter").mo80953a("计步基准：" + j10, new Object[0]);
                return;
            }
            long j12 = j10 - c20207b.f99989d;
            C20207b c20207b2 = C20207b.this;
            if (j12 < 0) {
                c20207b2.f99989d = j10;
                return;
            }
            InterfaceC16571p interfaceC16571p = c20207b2.f99990e;
            if (interfaceC16571p != null) {
                interfaceC16571p.invoke(Long.valueOf(j12), Float.valueOf(j12 * C20207b.this.f99986a));
            }
        }
    }

    public C20207b(float f10) {
        this.f99986a = f10;
    }

    /* JADX INFO: renamed from: e */
    public final void m95567e(Context context, InterfaceC16571p<? super Long, ? super Float, C20221e0> interfaceC16571p) {
        context.getClass();
        interfaceC16571p.getClass();
        m95568f();
        Object systemService = context.getSystemService(C11807bt.f67045ac);
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(19) : null;
        if (sensorManager == null || defaultSensor == null) {
            C15836a.f84054a.m80962q("SportStepCounter").mo80959n("无硬件计步传感器，室内距离恒 0", new Object[0]);
            return;
        }
        this.f99987b = sensorManager;
        this.f99988c = defaultSensor;
        this.f99990e = interfaceC16571p;
        this.f99989d = -1L;
        sensorManager.registerListener(this.f99991f, defaultSensor, 3);
        C15836a.f84054a.m80962q("SportStepCounter").mo80953a("计步开始，步幅=" + this.f99986a + "m", new Object[0]);
    }

    /* JADX INFO: renamed from: f */
    public final void m95568f() {
        SensorManager sensorManager;
        Sensor sensor = this.f99988c;
        if (sensor != null && (sensorManager = this.f99987b) != null) {
            sensorManager.unregisterListener(this.f99991f, sensor);
        }
        this.f99987b = null;
        this.f99988c = null;
        this.f99990e = null;
        this.f99989d = -1L;
    }

    /* JADX INFO: renamed from: xl.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final float m95569a(int i10, boolean z10) {
            if (i10 <= 0) {
                i10 = 170;
            }
            return (i10 / 100.0f) * (z10 ? 0.65f : 0.413f);
        }

        public a() {
        }
    }
}
