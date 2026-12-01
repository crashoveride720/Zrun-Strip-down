package androidx.media3.effect;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.effect.C1081f;
import androidx.media3.effect.C1093r;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p567q2.C17581q0;
import p567q2.C17582r;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.C18643w0;
import p718x2.C19874l;
import p718x2.InterfaceC19895q0;

/* JADX INFO: renamed from: androidx.media3.effect.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1081f extends AbstractC1091p {

    /* JADX INFO: renamed from: w */
    public static final int[] f4892w = {2, 3, 6, 7, 8, 9, 11, 14};

    /* JADX INFO: renamed from: x */
    public static final int[] f4893x = {ScreenUtil.DEFAULT_HEIGHT, 1088};

    /* JADX INFO: renamed from: y */
    public static final long f4894y;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17584s f4895d;

    /* JADX INFO: renamed from: e */
    public InterfaceC19895q0 f4896e;

    /* JADX INFO: renamed from: f */
    public final int f4897f;

    /* JADX INFO: renamed from: g */
    public final Surface f4898g;

    /* JADX INFO: renamed from: h */
    public final SurfaceTexture f4899h;

    /* JADX INFO: renamed from: i */
    public final float[] f4900i;

    /* JADX INFO: renamed from: j */
    public final Queue<C17582r> f4901j;

    /* JADX INFO: renamed from: k */
    public final ScheduledExecutorService f4902k;

    /* JADX INFO: renamed from: l */
    public final boolean f4903l;

    /* JADX INFO: renamed from: m */
    public int f4904m;

    /* JADX INFO: renamed from: n */
    public int f4905n;

    /* JADX INFO: renamed from: o */
    public boolean f4906o;

    /* JADX INFO: renamed from: p */
    public C17582r f4907p;

    /* JADX INFO: renamed from: q */
    public C17582r f4908q;

    /* JADX INFO: renamed from: r */
    public boolean f4909r;

    /* JADX INFO: renamed from: s */
    public Future<?> f4910s;

    /* JADX INFO: renamed from: t */
    public CountDownLatch f4911t;

    /* JADX INFO: renamed from: u */
    public volatile boolean f4912u;

    /* JADX INFO: renamed from: v */
    public volatile RuntimeException f4913v;

    static {
        f4894y = C18643w0.m90353B0() ? 20000L : 500L;
    }

    public C1081f(InterfaceC17584s interfaceC17584s, final C1093r c1093r, boolean z10, boolean z11) throws C17581q0 {
        super(c1093r);
        this.f4895d = interfaceC17584s;
        this.f4909r = z10;
        this.f4903l = z11;
        try {
            int iM90303m = C18632r.m90303m();
            this.f4897f = iM90303m;
            SurfaceTexture surfaceTexture = new SurfaceTexture(iM90303m);
            this.f4899h = surfaceTexture;
            this.f4900i = new float[16];
            this.f4901j = new ConcurrentLinkedQueue();
            this.f4902k = C18643w0.m90375M0("ExtTexMgr:Timer");
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: x2.v0
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    C1081f.m5642u(this.f98813a, c1093r, surfaceTexture2);
                }
            });
            this.f4898g = new Surface(surfaceTexture);
        } catch (C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m5635A(C1081f c1081f) {
        c1081f.getClass();
        C19874l.m94509e("VideoFrameProcessor", "SurfaceTextureInput", -9223372036854775807L);
        if (c1081f.f4909r) {
            c1081f.f4901j.add((C17582r) C18598a.m90016e(c1081f.f4908q));
        }
        if (!c1081f.f4912u) {
            if (c1081f.f4906o) {
                c1081f.m5652H();
            }
            c1081f.f4905n++;
            c1081f.m5650E();
            return;
        }
        c1081f.f4899h.updateTexImage();
        c1081f.f4901j.poll();
        if (c1081f.f4911t == null || !c1081f.f4901j.isEmpty()) {
            return;
        }
        c1081f.f4911t.countDown();
    }

    /* JADX INFO: renamed from: D */
    public static float m5636D(float f10, int i10) {
        int i11 = i10;
        for (int i12 = 2; i12 <= 256; i12 *= 2) {
            int i13 = (((i10 + i12) - 1) / i12) * i12;
            if (m5638I(i13, f10, i10) < m5638I(i11, f10, i10)) {
                i11 = i13;
            }
        }
        for (int i14 : f4893x) {
            if (i14 >= i10 && m5638I(i14, f10, i10) < m5638I(i11, f10, i10)) {
                i11 = i14;
            }
        }
        return m5638I(i11, f10, i10) > 1.0E-9f ? f10 : i10 / i11;
    }

    /* JADX INFO: renamed from: G */
    public static void m5637G(float[] fArr, long j10, int i10, int i11) {
        byte b10;
        byte b11;
        boolean z10 = true;
        boolean z11 = fArr.length != 16;
        for (int i12 : f4892w) {
            z11 |= Math.abs(fArr[i12]) > 1.0E-9f;
        }
        boolean z12 = z11 | (Math.abs(fArr[10] - 1.0f) > 1.0E-9f) | (Math.abs(fArr[15] - 1.0f) > 1.0E-9f);
        byte b12 = 12;
        byte b13 = 4;
        if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
            z10 = (Math.abs(fArr[4]) > 1.0E-9f) | z12 | (Math.abs(fArr[1]) > 1.0E-9f);
            b11 = 13;
            b13 = 5;
            b10 = 0;
        } else if (Math.abs(fArr[1]) <= 1.0E-9f || Math.abs(fArr[4]) <= 1.0E-9f) {
            b10 = -1;
            b11 = -1;
            b12 = -1;
            b13 = -1;
        } else {
            z10 = z12 | (Math.abs(fArr[0]) > 1.0E-9f) | (Math.abs(fArr[5]) > 1.0E-9f);
            b11 = 12;
            b12 = 13;
            b10 = 1;
        }
        if (z10) {
            C19874l.m94510f("ExternalTextureManager", "SurfaceTextureTransformFix", j10, "Unable to apply SurfaceTexture fix", new Object[0]);
            return;
        }
        float f10 = fArr[b10];
        float f11 = fArr[b12];
        if (Math.abs(f10) + 1.0E-9f < 1.0f) {
            float fCopySign = Math.copySign(m5636D(Math.abs(f10), i10), f10);
            C19874l.m94510f("ExternalTextureManager", "SurfaceTextureTransformFix", j10, "Width scale adjusted.", new Object[0]);
            fArr[b10] = fCopySign;
            fArr[b12] = ((f10 - fCopySign) * 0.5f) + f11;
        }
        float f12 = fArr[b13];
        float f13 = fArr[b11];
        if (Math.abs(f12) + 1.0E-9f < 1.0f) {
            float fCopySign2 = Math.copySign(m5636D(Math.abs(f12), i11), f12);
            C19874l.m94510f("ExternalTextureManager", "SurfaceTextureTransformFix", j10, "Height scale adjusted.", new Object[0]);
            fArr[b13] = fCopySign2;
            fArr[b11] = ((f12 - fCopySign2) * 0.5f) + f13;
        }
    }

    /* JADX INFO: renamed from: I */
    public static float m5638I(int i10, float f10, int i11) {
        float fAbs = 1.0f;
        for (int i12 = 0; i12 <= 2; i12++) {
            float f11 = ((i11 - i12) / i10) - f10;
            if (Math.abs(f11) < fAbs) {
                fAbs = Math.abs(f11);
            }
        }
        return fAbs;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m5639r(C1081f c1081f) {
        c1081f.f4907p = null;
        if (!c1081f.f4906o || !c1081f.f4901j.isEmpty()) {
            c1081f.m5650E();
            return;
        }
        c1081f.f4906o = false;
        ((InterfaceC19895q0) C18598a.m90016e(c1081f.f4896e)).mo5578g();
        C19874l.m94509e("ExternalTextureManager", "SignalEOS", Long.MIN_VALUE);
        c1081f.m5648B();
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m5641t(C1081f c1081f) {
        if (c1081f.f4909r) {
            c1081f.f4912u = true;
        }
        if (!c1081f.f4901j.isEmpty() || c1081f.f4907p != null) {
            c1081f.f4906o = true;
            c1081f.m5652H();
        } else {
            ((InterfaceC19895q0) C18598a.m90016e(c1081f.f4896e)).mo5578g();
            C19874l.m94509e("ExternalTextureManager", "SignalEOS", Long.MIN_VALUE);
            c1081f.m5648B();
        }
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m5642u(final C1081f c1081f, C1093r c1093r, SurfaceTexture surfaceTexture) {
        c1081f.getClass();
        c1093r.m5765k(new C1093r.b() { // from class: x2.z0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1081f.m5635A(this.f98830a);
            }
        }, false);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m5643v(C1081f c1081f) {
        c1081f.f4904m++;
        c1081f.m5650E();
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m5644w(C1081f c1081f, InterfaceC1084i interfaceC1084i) {
        c1081f.f4904m = 0;
        c1081f.f4896e = (InterfaceC19895q0) interfaceC1084i;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m5646y(C1081f c1081f) {
        c1081f.getClass();
        try {
            c1081f.m5651F();
        } catch (RuntimeException e10) {
            c1081f.f4913v = e10;
            C18642w.m90340e("ExtTexMgr", "Failed to remove texture frames", e10);
            if (c1081f.f4911t != null) {
                c1081f.f4911t.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m5648B() {
        Future<?> future = this.f4910s;
        if (future != null) {
            future.cancel(false);
        }
        this.f4910s = null;
    }

    /* JADX INFO: renamed from: C */
    public final void m5649C() {
        if (this.f4905n == this.f4901j.size()) {
            return;
        }
        C18642w.m90344i("ExtTexMgr", C18643w0.m90358E("Forcing EOS after missing %d frames for %d ms, with available frame count: %d", Integer.valueOf(this.f4901j.size()), Long.valueOf(f4894y), Integer.valueOf(this.f4905n)));
        this.f4906o = false;
        this.f4907p = null;
        this.f4912u = true;
        m5651F();
        this.f4901j.clear();
        mo5597q();
    }

    /* JADX INFO: renamed from: E */
    public final void m5650E() {
        if (this.f4904m == 0 || this.f4905n == 0 || this.f4907p != null) {
            return;
        }
        this.f4899h.updateTexImage();
        this.f4905n--;
        C17582r c17582rElement = this.f4901j.element();
        this.f4907p = c17582rElement;
        this.f4904m--;
        this.f4899h.getTransformMatrix(this.f4900i);
        long timestamp = (this.f4899h.getTimestamp() / 1000) + c17582rElement.f89705b;
        if (this.f4903l) {
            float[] fArr = this.f4900i;
            C1072a c1072a = c17582rElement.f89704a;
            m5637G(fArr, timestamp, c1072a.f4711v, c1072a.f4712w);
        }
        ((InterfaceC19895q0) C18598a.m90016e(this.f4896e)).mo94521f(this.f4900i);
        InterfaceC19895q0 interfaceC19895q0 = (InterfaceC19895q0) C18598a.m90016e(this.f4896e);
        InterfaceC17584s interfaceC17584s = this.f4895d;
        int i10 = this.f4897f;
        C1072a c1072a2 = c17582rElement.f89704a;
        interfaceC19895q0.mo5581j(interfaceC17584s, new C17586t(i10, -1, -1, c1072a2.f4711v, c1072a2.f4712w), timestamp);
        C18598a.m90020i(this.f4901j.remove());
        C19874l.m94509e("VideoFrameProcessor", "QueueFrame", timestamp);
    }

    /* JADX INFO: renamed from: F */
    public final void m5651F() {
        while (true) {
            int i10 = this.f4905n;
            if (i10 <= 0) {
                break;
            }
            this.f4905n = i10 - 1;
            this.f4899h.updateTexImage();
            this.f4901j.remove();
        }
        if (this.f4911t == null || !this.f4901j.isEmpty()) {
            return;
        }
        this.f4911t.countDown();
    }

    /* JADX INFO: renamed from: H */
    public final void m5652H() {
        m5648B();
        this.f4910s = this.f4902k.schedule(new Runnable() { // from class: x2.x0
            @Override // java.lang.Runnable
            public final void run() {
                C1081f c1081f = this.f98821a;
                c1081f.f5010a.m5764j(new C1093r.b() { // from class: x2.s0
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() {
                        this.f98781a.m5649C();
                    }
                });
            }
        }, f4894y, TimeUnit.MILLISECONDS);
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: a */
    public void mo5604a(C17586t c17586t) {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.y0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1081f.m5639r(this.f98824a);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: c */
    public void mo5653c() {
        this.f4912u = true;
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: d */
    public void mo5591d() throws C17581q0 {
        this.f4904m = 0;
        this.f4907p = null;
        this.f4901j.clear();
        this.f4908q = null;
        super.mo5591d();
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: e */
    public void mo5592e() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.a1
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1081f.m5643v(this.f98643a);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: f */
    public Surface mo5654f() {
        return this.f4898g;
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: g */
    public int mo5593g() {
        return this.f4901j.size();
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: j */
    public void mo5655j(C17582r c17582r) {
        this.f4908q = c17582r;
        if (!this.f4909r) {
            this.f4901j.add(c17582r);
        }
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.u0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                this.f98810a.f4912u = false;
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: k */
    public void mo5595k() {
        this.f4899h.release();
        this.f4898g.release();
        this.f4902k.shutdownNow();
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: l */
    public void mo5656l() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f4911t = countDownLatch;
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.w0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1081f.m5646y(this.f98818a);
            }
        });
        try {
            if (!countDownLatch.await(f4894y, TimeUnit.MILLISECONDS)) {
                C18642w.m90344i("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            C18642w.m90344i("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.f4911t = null;
        if (this.f4913v != null) {
            throw this.f4913v;
        }
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: m */
    public void mo5657m(C17582r c17582r, boolean z10) {
        this.f4909r = z10;
        if (z10) {
            this.f4908q = c17582r;
            SurfaceTexture surfaceTexture = this.f4899h;
            C1072a c1072a = c17582r.f89704a;
            surfaceTexture.setDefaultBufferSize(c1072a.f4711v, c1072a.f4712w);
        }
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: p */
    public void mo5596p(final InterfaceC1084i interfaceC1084i) {
        C18598a.m90018g(interfaceC1084i instanceof InterfaceC19895q0);
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.r0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1081f.m5644w(this.f98776a, interfaceC1084i);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: q */
    public void mo5597q() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.t0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1081f.m5641t(this.f98803a);
            }
        });
    }
}
