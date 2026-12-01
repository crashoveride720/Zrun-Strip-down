package p001a0;

import android.util.Size;
import androidx.camera.core.AbstractC0665b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p022b0.C1377i1;
import p022b0.C1398n2;
import p022b0.C1412r0;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1408q0;
import p022b0.InterfaceC1416s0;
import p038c0.C2082p;
import p038c0.C2083q;
import p270d0.C12936a;
import p381i0.C14430b;
import p401j0.C14711b;
import p425k0.C15171y;
import p518og.InterfaceFutureC16850n;
import p630t1.C18590d;
import p742y.AbstractC20324n;
import p742y.C20282c0;

/* JADX INFO: renamed from: a0.z */
/* JADX INFO: loaded from: classes.dex */
public class C0060z {

    /* JADX INFO: renamed from: f */
    public static int f141f;

    /* JADX INFO: renamed from: g */
    public static final C14430b f142g = new C14430b();

    /* JADX INFO: renamed from: a */
    public final C1377i1 f143a;

    /* JADX INFO: renamed from: b */
    public final C1412r0 f144b;

    /* JADX INFO: renamed from: c */
    public final C0052v f145c;

    /* JADX INFO: renamed from: d */
    public final C0041p0 f146d;

    /* JADX INFO: renamed from: e */
    public final C0052v.c f147e;

    public C0060z(C1377i1 c1377i1, Size size, AbstractC20324n abstractC20324n, boolean z10, Size size2, int i10) {
        C2082p.m8933a();
        this.f143a = c1377i1;
        this.f144b = C1412r0.a.m7528j(c1377i1).m7537h();
        C0052v c0052v = new C0052v();
        this.f145c = c0052v;
        Executor executorM7343d0 = c1377i1.m7343d0(C12936a.m69826c());
        Objects.requireNonNull(executorM7343d0);
        C0041p0 c0041p0 = new C0041p0(executorM7343d0, abstractC20324n != null ? new C15171y(abstractC20324n) : null);
        this.f146d = c0041p0;
        C0052v.c cVarM192m = C0052v.c.m192m(size, c1377i1.mo7212c(), m216i(), z10, c1377i1.m7342c0(), size2, i10);
        this.f147e = cVarM192m;
        c0041p0.m116p(c0052v.m185q(cVarM192m));
    }

    /* JADX INFO: renamed from: a */
    public void m208a() {
        C2082p.m8933a();
        this.f145c.m181m();
        this.f146d.m115n();
    }

    /* JADX INFO: renamed from: b */
    public final C0032l m209b(int i10, InterfaceC1408q0 interfaceC1408q0, AbstractC0021f1 abstractC0021f1, InterfaceC0053v0 interfaceC0053v0) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(interfaceC1408q0.hashCode());
        List<InterfaceC1416s0> listMo7511a = interfaceC1408q0.mo7511a();
        Objects.requireNonNull(listMo7511a);
        for (InterfaceC1416s0 interfaceC1416s0 : listMo7511a) {
            C1412r0.a aVar = new C1412r0.a();
            aVar.m7548u(this.f144b.m7524k());
            aVar.m7534e(this.f144b.m7520g());
            aVar.m7530a(abstractC0021f1.mo76p());
            aVar.m7535f(this.f147e.m195k());
            aVar.m7546s(m219l());
            if (C14711b.m76408j(this.f147e.mo14d())) {
                if (f142g.m75364a()) {
                    aVar.m7533d(C1412r0.f6487i, Integer.valueOf(abstractC0021f1.mo74n()));
                }
                aVar.m7533d(C1412r0.f6488j, Integer.valueOf(m214g(abstractC0021f1)));
            }
            aVar.m7534e(interfaceC1416s0.mo7572a().m7520g());
            aVar.m7536g(strValueOf, Integer.valueOf(interfaceC1416s0.getId()));
            aVar.m7544q(i10);
            aVar.m7532c(this.f147e.m193a());
            arrayList.add(aVar.m7537h());
        }
        return new C0032l(arrayList, interfaceC0053v0);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1408q0 m210c() {
        InterfaceC1408q0 interfaceC1408q0M7338Y = this.f143a.m7338Y(C20282c0.m95752b());
        Objects.requireNonNull(interfaceC1408q0M7338Y);
        return interfaceC1408q0M7338Y;
    }

    /* JADX INFO: renamed from: d */
    public final C0043q0 m211d(int i10, InterfaceC1408q0 interfaceC1408q0, AbstractC0021f1 abstractC0021f1, InterfaceC0053v0 interfaceC0053v0, InterfaceFutureC16850n<Void> interfaceFutureC16850n) {
        return new C0043q0(interfaceC1408q0, abstractC0021f1.mo73m(), abstractC0021f1.mo69i(), abstractC0021f1.mo74n(), abstractC0021f1.mo71k(), abstractC0021f1.mo75o(), interfaceC0053v0, interfaceFutureC16850n, i10);
    }

    /* JADX INFO: renamed from: e */
    public C18590d<C0032l, C0043q0> m212e(AbstractC0021f1 abstractC0021f1, InterfaceC0053v0 interfaceC0053v0, InterfaceFutureC16850n<Void> interfaceFutureC16850n) {
        C2082p.m8933a();
        InterfaceC1408q0 interfaceC1408q0M210c = m210c();
        int i10 = f141f;
        f141f = i10 + 1;
        return new C18590d<>(m209b(i10, interfaceC1408q0M210c, abstractC0021f1, interfaceC0053v0), m211d(i10, interfaceC1408q0M210c, abstractC0021f1, interfaceC0053v0, interfaceFutureC16850n));
    }

    /* JADX INFO: renamed from: f */
    public C1398n2.b m213f(Size size) {
        C1398n2.b bVarM7447p = C1398n2.b.m7447p(this.f143a, size);
        bVarM7447p.m7455h(this.f147e.m195k());
        if (this.f147e.m194h() != null) {
            bVarM7447p.m7468v(this.f147e.m194h());
        }
        return bVarM7447p;
    }

    /* JADX INFO: renamed from: g */
    public int m214g(AbstractC0021f1 abstractC0021f1) {
        boolean z10 = abstractC0021f1.mo72l() != null;
        boolean zM8944h = C2083q.m8944h(abstractC0021f1.mo69i(), this.f147e.mo19j());
        if (z10 && zM8944h) {
            return abstractC0021f1.mo68h() == 0 ? 100 : 95;
        }
        return abstractC0021f1.mo71k();
    }

    /* JADX INFO: renamed from: h */
    public int m215h() {
        C2082p.m8933a();
        return this.f145c.m176h();
    }

    /* JADX INFO: renamed from: i */
    public final int m216i() {
        Integer num = (Integer) this.f143a.mo7353h(C1377i1.f6352M, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f143a.mo7353h(InterfaceC1381j1.f6377h, null);
        return (num2 == null || num2.intValue() != 4101) ? 256 : 4101;
    }

    /* JADX INFO: renamed from: j */
    public void m217j(C0061z0.b bVar) {
        C2082p.m8933a();
        this.f147e.mo12b().accept(bVar);
    }

    /* JADX INFO: renamed from: k */
    public void m218k(AbstractC0665b.a aVar) {
        C2082p.m8933a();
        this.f145c.m184p(aVar);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m219l() {
        return this.f147e.m194h() != null;
    }

    /* JADX INFO: renamed from: m */
    public void m220m(C0043q0 c0043q0) {
        C2082p.m8933a();
        this.f147e.mo18i().accept(c0043q0);
    }
}
