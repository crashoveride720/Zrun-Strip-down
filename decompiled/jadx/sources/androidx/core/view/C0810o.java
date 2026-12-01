package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.core.view.o */
/* JADX INFO: loaded from: classes.dex */
public class C0810o {

    /* JADX INFO: renamed from: a */
    public final Context f3799a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0814p f3800b;

    /* JADX INFO: renamed from: c */
    public final b f3801c;

    /* JADX INFO: renamed from: d */
    public final a f3802d;

    /* JADX INFO: renamed from: e */
    public VelocityTracker f3803e;

    /* JADX INFO: renamed from: f */
    public float f3804f;

    /* JADX INFO: renamed from: g */
    public int f3805g;

    /* JADX INFO: renamed from: h */
    public int f3806h;

    /* JADX INFO: renamed from: i */
    public int f3807i;

    /* JADX INFO: renamed from: j */
    public final int[] f3808j;

    /* JADX INFO: renamed from: androidx.core.view.o$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        float mo4219a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.o$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo4217a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C0810o(Context context, InterfaceC0814p interfaceC0814p, b bVar, a aVar) {
        this.f3805g = -1;
        this.f3806h = -1;
        this.f3807i = -1;
        this.f3808j = new int[]{Integer.MAX_VALUE, 0};
        this.f3799a = context;
        this.f3800b = interfaceC0814p;
        this.f3801c = bVar;
        this.f3802d = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static void m4230c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = C0776f1.m4161g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = C0776f1.m4160f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    /* JADX INFO: renamed from: f */
    public static float m4231f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        C0855z0.m4329a(velocityTracker, motionEvent);
        C0855z0.m4330b(velocityTracker, 1000);
        return C0855z0.m4332d(velocityTracker, i10);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4232d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f3806h == source && this.f3807i == deviceId && this.f3805g == i10) {
            return false;
        }
        this.f3801c.mo4217a(this.f3799a, this.f3808j, motionEvent, i10);
        this.f3806h = source;
        this.f3807i = deviceId;
        this.f3805g = i10;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final float m4233e(MotionEvent motionEvent, int i10) {
        if (this.f3803e == null) {
            this.f3803e = VelocityTracker.obtain();
        }
        return this.f3802d.mo4219a(this.f3803e, motionEvent, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m4234g(MotionEvent motionEvent, int i10) {
        boolean zM4232d = m4232d(motionEvent, i10);
        if (this.f3808j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f3803e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3803e = null;
                return;
            }
            return;
        }
        float fM4233e = m4233e(motionEvent, i10) * this.f3800b.mo4271b();
        float fSignum = Math.signum(fM4233e);
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (zM4232d || (fSignum != Math.signum(this.f3804f) && fSignum != LlmConfig.TEMPERATURE_MIN)) {
            this.f3800b.mo4272c();
        }
        float fAbs = Math.abs(fM4233e);
        int[] iArr = this.f3808j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fM4233e, i11));
        if (this.f3800b.mo4270a(fMax)) {
            f10 = fMax;
        }
        this.f3804f = f10;
    }

    public C0810o(Context context, InterfaceC0814p interfaceC0814p) {
        this(context, interfaceC0814p, new b() { // from class: androidx.core.view.m
            @Override // androidx.core.view.C0810o.b
            /* JADX INFO: renamed from: a */
            public final void mo4217a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C0810o.m4230c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.n
            @Override // androidx.core.view.C0810o.a
            /* JADX INFO: renamed from: a */
            public final float mo4219a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C0810o.m4231f(velocityTracker, motionEvent, i10);
            }
        });
    }
}
