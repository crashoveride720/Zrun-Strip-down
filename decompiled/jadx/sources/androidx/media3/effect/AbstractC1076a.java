package androidx.media3.effect;

import java.util.concurrent.Executor;
import p518og.C16853q;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p631t2.C18617j0;
import p631t2.C18632r;
import p631t2.C18642w;
import p718x2.C19929y2;

/* JADX INFO: renamed from: androidx.media3.effect.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1076a implements InterfaceC1084i {

    /* JADX INFO: renamed from: a */
    public final C19929y2 f4824a;

    /* JADX INFO: renamed from: b */
    public InterfaceC1084i.b f4825b = new a();

    /* JADX INFO: renamed from: c */
    public InterfaceC1084i.c f4826c = new b();

    /* JADX INFO: renamed from: d */
    public InterfaceC1084i.a f4827d = new InterfaceC1084i.a() { // from class: x2.b
        @Override // androidx.media3.effect.InterfaceC1084i.a
        /* JADX INFO: renamed from: b */
        public final void mo5686b(C17581q0 c17581q0) {
            C18642w.m90340e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", c17581q0);
        }
    };

    /* JADX INFO: renamed from: e */
    public Executor f4828e = C16853q.m84205a();

    /* JADX INFO: renamed from: f */
    public int f4829f = -1;

    /* JADX INFO: renamed from: g */
    public int f4830g = -1;

    /* JADX INFO: renamed from: androidx.media3.effect.a$a */
    public class a implements InterfaceC1084i.b {
        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.a$b */
    public class b implements InterfaceC1084i.c {
        public b() {
        }
    }

    public AbstractC1076a(boolean z10, int i10) {
        this.f4824a = new C19929y2(z10, i10);
    }

    /* JADX INFO: renamed from: d */
    public abstract C18617j0 mo5577d(int i10, int i11) throws C17581q0;

    @Override // androidx.media3.effect.InterfaceC1084i
    public void flush() {
        this.f4824a.m94549e();
        this.f4825b.mo5605b();
        for (int i10 = 0; i10 < this.f4824a.m94545a(); i10++) {
            this.f4825b.mo5592e();
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: g */
    public void mo5578g() {
        this.f4826c.mo5606c();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: h */
    public void mo5579h(C17586t c17586t) {
        if (this.f4824a.m94556l(c17586t)) {
            this.f4824a.m94551g(c17586t);
            this.f4825b.mo5592e();
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: i */
    public void mo5580i(Executor executor, InterfaceC1084i.a aVar) {
        this.f4828e = executor;
        this.f4827d = aVar;
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: j */
    public void mo5581j(InterfaceC17584s interfaceC17584s, C17586t c17586t, long j10) {
        try {
            if (this.f4829f != c17586t.f89711d || this.f4830g != c17586t.f89712e || !this.f4824a.m94555k()) {
                int i10 = c17586t.f89711d;
                this.f4829f = i10;
                int i11 = c17586t.f89712e;
                this.f4830g = i11;
                C18617j0 c18617j0Mo5577d = mo5577d(i10, i11);
                this.f4824a.m94548d(interfaceC17584s, c18617j0Mo5577d.m90172b(), c18617j0Mo5577d.m90171a());
            }
            C17586t c17586tM94557m = this.f4824a.m94557m();
            C18632r.m90274D(c17586tM94557m.f89709b, c17586tM94557m.f89711d, c17586tM94557m.f89712e);
            if (mo5586o()) {
                C18632r.m90296f();
            }
            mo5582k(c17586t.f89708a, j10);
            this.f4825b.mo5604a(c17586t);
            this.f4826c.mo5607d(c17586tM94557m, j10);
        } catch (C17581q0 e10) {
            e = e10;
            this.f4828e.execute(new Runnable() { // from class: x2.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98640a.f4827d.mo5686b(C17581q0.m85838a(e));
                }
            });
        } catch (C18632r.a e11) {
            e = e11;
            this.f4828e.execute(new Runnable() { // from class: x2.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98640a.f4827d.mo5686b(C17581q0.m85838a(e));
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo5582k(int i10, long j10) throws C17581q0;

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: l */
    public void mo5583l(InterfaceC1084i.c cVar) {
        this.f4826c = cVar;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC1084i.c m5584m() {
        return this.f4826c;
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: n */
    public void mo5585n(InterfaceC1084i.b bVar) {
        this.f4825b = bVar;
        for (int i10 = 0; i10 < this.f4824a.m94552h(); i10++) {
            bVar.mo5592e();
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean mo5586o() {
        return true;
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    public void release() throws C17581q0 {
        try {
            this.f4824a.m94547c();
        } catch (C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }
}
