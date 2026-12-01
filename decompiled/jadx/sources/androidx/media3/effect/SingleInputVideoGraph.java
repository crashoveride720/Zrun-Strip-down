package androidx.media3.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.effect.SingleInputVideoGraph;
import java.util.List;
import java.util.concurrent.Executor;
import kg.AbstractC15407z;
import p518og.C16853q;
import p567q2.C17564i;
import p567q2.C17567j0;
import p567q2.C17581q0;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17579p0;
import p567q2.InterfaceC17583r0;
import p567q2.InterfaceC17585s0;
import p631t2.C18598a;
import p631t2.InterfaceC18631q0;

/* JADX INFO: loaded from: classes.dex */
public class SingleInputVideoGraph implements InterfaceC17585s0 {

    /* JADX INFO: renamed from: a */
    public final Context f4808a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17583r0.b f4809b;

    /* JADX INFO: renamed from: c */
    public final C17564i f4810c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17585s0.b f4811d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17570l f4812e;

    /* JADX INFO: renamed from: f */
    public final Executor f4813f;

    /* JADX INFO: renamed from: g */
    public final boolean f4814g;

    /* JADX INFO: renamed from: h */
    public InterfaceC17583r0 f4815h;

    /* JADX INFO: renamed from: i */
    public C17567j0 f4816i;

    /* JADX INFO: renamed from: k */
    public boolean f4818k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f4819l;

    /* JADX INFO: renamed from: j */
    public AbstractC15407z<InterfaceC17574n> f4817j = AbstractC15407z.m79719C();

    /* JADX INFO: renamed from: m */
    public int f4820m = -1;

    /* JADX INFO: renamed from: androidx.media3.effect.SingleInputVideoGraph$a */
    public class C1075a implements InterfaceC17583r0.c {

        /* JADX INFO: renamed from: a */
        public long f4822a;

        public C1075a() {
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: a */
        public void mo5570a(final long j10, final boolean z10) {
            if (j10 == 0) {
                SingleInputVideoGraph.this.f4819l = true;
            }
            this.f4822a = j10;
            SingleInputVideoGraph.this.f4813f.execute(new Runnable() { // from class: x2.r2
                @Override // java.lang.Runnable
                public final void run() {
                    SingleInputVideoGraph.this.f4811d.mo78689a(j10, z10);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: b */
        public void mo5571b(final C17581q0 c17581q0) {
            SingleInputVideoGraph.this.f4813f.execute(new Runnable() { // from class: x2.s2
                @Override // java.lang.Runnable
                public final void run() {
                    SingleInputVideoGraph.this.f4811d.mo78691b(c17581q0);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: c */
        public void mo5572c() {
            SingleInputVideoGraph.this.f4813f.execute(new Runnable() { // from class: x2.p2
                @Override // java.lang.Runnable
                public final void run() {
                    SingleInputVideoGraph.C1075a c1075a = this.f98770a;
                    SingleInputVideoGraph.this.f4811d.mo78693c(c1075a.f4822a);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: d */
        public void mo5573d(final int i10, final int i11) {
            SingleInputVideoGraph.this.f4813f.execute(new Runnable() { // from class: x2.q2
                @Override // java.lang.Runnable
                public final void run() {
                    SingleInputVideoGraph.this.f4811d.mo78695d(i10, i11);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: e */
        public void mo5574e(final float f10) {
            SingleInputVideoGraph.this.f4813f.execute(new Runnable() { // from class: x2.o2
                @Override // java.lang.Runnable
                public final void run() {
                    SingleInputVideoGraph.this.f4811d.mo78696e(f10);
                }
            });
        }
    }

    public SingleInputVideoGraph(Context context, InterfaceC17583r0.b bVar, C17564i c17564i, InterfaceC17585s0.b bVar2, InterfaceC17570l interfaceC17570l, Executor executor, boolean z10) {
        this.f4808a = context;
        this.f4809b = bVar;
        this.f4810c = c17564i;
        this.f4811d = bVar2;
        this.f4812e = interfaceC17570l;
        this.f4813f = executor;
        this.f4814g = z10;
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: a */
    public void mo5549a(long j10) {
        C18598a.m90020i(this.f4815h);
        this.f4815h.mo5515a(j10);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: b */
    public void mo5550b() {
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: c */
    public void mo5551c(C17567j0 c17567j0) {
        this.f4816i = c17567j0;
        InterfaceC17583r0 interfaceC17583r0 = this.f4815h;
        if (interfaceC17583r0 != null) {
            interfaceC17583r0.mo5517c(c17567j0);
        }
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: d */
    public boolean mo5552d(int i10) {
        C18598a.m90020i(this.f4815h);
        return this.f4815h.mo5524j();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: e */
    public void mo5553e() {
        ((InterfaceC17583r0) C18598a.m90020i(this.f4815h)).mo5519e();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: f */
    public void mo5554f(int i10, int i11, C1072a c1072a, List<InterfaceC17574n> list, long j10) {
        C18598a.m90020i(this.f4815h);
        this.f4815h.mo5523i(i11, c1072a, new AbstractC15407z.a().m79745k(list).m79745k(this.f4817j).m79747m(), j10);
    }

    @Override // p567q2.InterfaceC17585s0
    public void flush() {
        C18598a.m90020i(this.f4815h);
        this.f4815h.flush();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: g */
    public void mo5555g(List<InterfaceC17574n> list) {
        this.f4817j = AbstractC15407z.m79735w(list);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: h */
    public boolean mo5556h(int i10, Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0) {
        C18598a.m90020i(this.f4815h);
        return this.f4815h.mo5516b(bitmap, interfaceC18631q0);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: i */
    public Surface mo5557i(int i10) {
        C18598a.m90020i(this.f4815h);
        return this.f4815h.mo5518d();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: j */
    public boolean mo5558j() {
        return this.f4819l;
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: k */
    public void mo5559k(InterfaceC17579p0 interfaceC17579p0) {
        C18598a.m90013b(interfaceC17579p0.equals(InterfaceC17579p0.f89701a), "SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings");
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: l */
    public int mo5560l(int i10) {
        C18598a.m90020i(this.f4815h);
        return this.f4815h.mo5525k();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: m */
    public void mo5561m(int i10) throws C17581q0 {
        C18598a.m90020i(Boolean.valueOf(this.f4815h == null && !this.f4818k));
        C18598a.m90019h(this.f4820m == -1, "This VideoGraph supports only one input.");
        this.f4820m = i10;
        InterfaceC17583r0 interfaceC17583r0Mo5537a = this.f4809b.mo5537a(this.f4808a, this.f4812e, this.f4810c, this.f4814g, C16853q.m84205a(), new C1075a());
        this.f4815h = interfaceC17583r0Mo5537a;
        C17567j0 c17567j0 = this.f4816i;
        if (c17567j0 != null) {
            interfaceC17583r0Mo5537a.mo5517c(c17567j0);
        }
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: n */
    public void mo5562n(int i10) {
        C18598a.m90020i(this.f4815h);
        this.f4815h.mo5520f();
    }

    @Override // p567q2.InterfaceC17585s0
    public void release() {
        if (this.f4818k) {
            return;
        }
        InterfaceC17583r0 interfaceC17583r0 = this.f4815h;
        if (interfaceC17583r0 != null) {
            interfaceC17583r0.release();
        }
        this.f4818k = true;
    }

    public static final class Factory implements InterfaceC17585s0.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17583r0.b f4821a;

        public Factory() {
            this(new DefaultVideoFrameProcessor.Factory.Builder().build());
        }

        @Override // p567q2.InterfaceC17585s0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleInputVideoGraph mo5563a(Context context, C17564i c17564i, InterfaceC17570l interfaceC17570l, InterfaceC17585s0.b bVar, Executor executor, long j10, boolean z10) {
            return new SingleInputVideoGraph(context, this.f4821a, c17564i, bVar, interfaceC17570l, executor, z10);
        }

        public Factory(InterfaceC17583r0.b bVar) {
            this.f4821a = bVar;
        }
    }
}
