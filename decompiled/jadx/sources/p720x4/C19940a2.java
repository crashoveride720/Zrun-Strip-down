package p720x4;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import androidx.media3.common.C1072a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kg.AbstractC15348b0;
import p518og.C16844h;
import p518og.InterfaceC16843g;
import p518og.InterfaceFutureC16850n;
import p567q2.C17555d0;
import p567q2.C17564i;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.C18622m;
import p631t2.InterfaceC18610g;

/* JADX INFO: renamed from: x4.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19940a2 implements InterfaceC19937a {

    /* JADX INFO: renamed from: a */
    public final Context f98865a;

    /* JADX INFO: renamed from: b */
    public final C20047z f98866b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18610g f98867c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC19937a.c f98868d;

    /* JADX INFO: renamed from: e */
    public final boolean f98869e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f98870f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19965f2 f98871g;

    /* JADX INFO: renamed from: h */
    public int f98872h;

    /* JADX INFO: renamed from: i */
    public volatile int f98873i;

    /* JADX INFO: renamed from: x4.a2$a */
    public class a implements InterfaceC16843g<Bitmap> {
        public a() {
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: a */
        public void mo72458a(Throwable th2) {
            C19940a2.this.f98868d.mo94575f(C20013q1.m95009a(th2, 2000));
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final Bitmap bitmap) {
            C19940a2.this.f98873i = 50;
            C1072a c1072aM5454P = new C1072a.b().m5472h0(bitmap.getHeight()).m5453D0(bitmap.getWidth()).m5489y0("image/raw").m5460V(C17564i.f89480i).m5454P();
            final C1072a c1072aM5454P2 = (C19940a2.this.f98869e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) ? c1072aM5454P.m5405b().m5489y0("image/jpeg_r").m5454P() : c1072aM5454P;
            try {
                C19940a2.this.f98868d.mo94572b(c1072aM5454P, 2);
                C19940a2.this.f98870f.submit(new Runnable() { // from class: x4.z1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19940a2.this.m94603j(bitmap, c1072aM5454P2);
                    }
                });
            } catch (RuntimeException e10) {
                C19940a2.this.f98868d.mo94575f(C20013q1.m95009a(e10, 1000));
            }
        }
    }

    /* JADX INFO: renamed from: x4.a2$b */
    public static final class b implements InterfaceC19937a.b {

        /* JADX INFO: renamed from: a */
        public final Context f98875a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18610g f98876b;

        public b(Context context, InterfaceC18610g interfaceC18610g) {
            this.f98875a = context;
            this.f98876b = interfaceC18610g;
        }

        @Override // p720x4.InterfaceC19937a.b
        /* JADX INFO: renamed from: a */
        public InterfaceC19937a mo94570a(C20047z c20047z, Looper looper, InterfaceC19937a.c cVar, InterfaceC19937a.a aVar) {
            return new C19940a2(this.f98875a, c20047z, cVar, this.f98876b, aVar.f98845b, null);
        }
    }

    public C19940a2(Context context, C20047z c20047z, InterfaceC19937a.c cVar, InterfaceC18610g interfaceC18610g, boolean z10) {
        C18598a.m90018g(c20047z.f99526e != -9223372036854775807L);
        C18598a.m90018g(c20047z.f99527f != -2147483647);
        this.f98865a = context;
        this.f98866b = c20047z;
        this.f98868d = cVar;
        this.f98867c = interfaceC18610g;
        this.f98869e = z10;
        this.f98870f = Executors.newSingleThreadScheduledExecutor();
        this.f98872h = 0;
    }

    @Override // p720x4.InterfaceC19937a
    /* JADX INFO: renamed from: d */
    public int mo94568d(C19960e2 c19960e2) {
        if (this.f98872h == 2) {
            c19960e2.f99006a = this.f98873i;
        }
        return this.f98872h;
    }

    @Override // p720x4.InterfaceC19937a
    /* JADX INFO: renamed from: g */
    public AbstractC15348b0<Integer, String> mo94569g() {
        return AbstractC15348b0.m79337p();
    }

    /* JADX INFO: renamed from: j */
    public final void m94603j(final Bitmap bitmap, final C1072a c1072a) {
        try {
            InterfaceC19965f2 interfaceC19965f2 = this.f98871g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (interfaceC19965f2 == null) {
                this.f98871g = this.f98868d.mo94571a(c1072a);
                this.f98870f.schedule(new Runnable() { // from class: x4.x1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f99509a.m94603j(bitmap, c1072a);
                    }
                }, 10L, timeUnit);
                return;
            }
            C20047z c20047z = this.f98866b;
            int iMo94757b = interfaceC19965f2.mo94757b(bitmap, new C18622m(c20047z.f99526e, c20047z.f99527f));
            if (iMo94757b == 1) {
                this.f98873i = 100;
                this.f98871g.mo94760g();
            } else if (iMo94757b == 2) {
                this.f98870f.schedule(new Runnable() { // from class: x4.y1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f99516a.m94603j(bitmap, c1072a);
                    }
                }, 10L, timeUnit);
            } else {
                if (iMo94757b != 3) {
                    throw new IllegalStateException();
                }
                this.f98873i = 100;
            }
        } catch (RuntimeException e10) {
            this.f98868d.mo94575f(C20013q1.m95009a(e10, 1000));
        } catch (C20013q1 e11) {
            this.f98868d.mo94575f(e11);
        }
    }

    @Override // p720x4.InterfaceC19937a
    public void release() {
        this.f98872h = 0;
        this.f98870f.shutdownNow();
    }

    @Override // p720x4.InterfaceC19937a
    public void start() {
        InterfaceFutureC16850n<Bitmap> interfaceFutureC16850nM84194c;
        this.f98872h = 2;
        this.f98868d.mo94574e(this.f98866b.f99526e);
        this.f98868d.mo94573c(1);
        String strM94733d = C19961e3.m94733d(this.f98865a, this.f98866b.f99522a);
        if (strM94733d == null || !this.f98867c.mo90054a(strM94733d)) {
            interfaceFutureC16850nM84194c = C16844h.m84194c(C17555d0.m85646c("Attempted to load a Bitmap from unsupported MIME type: " + strM94733d));
        } else {
            interfaceFutureC16850nM84194c = this.f98867c.mo90055b(((C17590w.h) C18598a.m90016e(this.f98866b.f99522a.f89736b)).f89831a);
        }
        C16844h.m84192a(interfaceFutureC16850nM84194c, new a(), this.f98870f);
    }

    public /* synthetic */ C19940a2(Context context, C20047z c20047z, InterfaceC19937a.c cVar, InterfaceC18610g interfaceC18610g, boolean z10, a aVar) {
        this(context, c20047z, cVar, interfaceC18610g, z10);
    }
}
