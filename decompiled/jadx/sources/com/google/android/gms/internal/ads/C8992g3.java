package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.g3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8992g3 implements InterfaceC9589w4 {

    /* JADX INFO: renamed from: a */
    public m94 f48102a;

    /* JADX INFO: renamed from: b */
    public lv5 f48103b;

    /* JADX INFO: renamed from: c */
    public long f48104c;

    /* JADX INFO: renamed from: d */
    public long f48105d;

    /* JADX INFO: renamed from: e */
    public int f48106e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9214m3 f48107f;

    public C8992g3(C9214m3 c9214m3, Context context, int i10) {
        Objects.requireNonNull(c9214m3);
        this.f48107f = c9214m3;
        m93.m52727v(context);
        this.f48102a = m94.m52735r();
        this.f48105d = -9223372036854775807L;
        InterfaceC9477t4 interfaceC9477t4 = InterfaceC9477t4.f56783a;
    }

    /* JADX INFO: renamed from: a */
    public static final void m49559a(lv5 lv5Var) {
        gt5 gt5VarM52485a = lv5Var.m52485a();
        gt5VarM52485a.m49991f(C9214m3.m52576c(lv5Var.f52254G));
        gt5VarM52485a.m50013q();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: G0 */
    public final void mo49560G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: I0 */
    public final boolean mo49561I0() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: J0 */
    public final Surface mo49562J0() {
        g64.m49637h(false);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: L0 */
    public final void mo49563L0() {
        C9214m3 c9214m3 = this.f48107f;
        c9214m3.m52580a(this.f48105d);
        if (c9214m3.m52578B() >= c9214m3.m52579C()) {
            c9214m3.m52591n();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: N0 */
    public final void mo49564N0() {
        this.f48107f.m52584g();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: Q0 */
    public final void mo49565Q0() {
        C9214m3 c9214m3 = this.f48107f;
        if (c9214m3.m52603z().m51109c() == 0) {
            c9214m3.m52595r();
            return;
        }
        j53 j53Var = new j53(10);
        boolean z10 = true;
        while (c9214m3.m52603z().m51109c() > 0) {
            C9177l3 c9177l3 = (C9177l3) c9214m3.m52603z().m51110d();
            c9177l3.getClass();
            if (z10) {
                int i10 = c9177l3.f51791b;
                if (i10 == 0 || i10 == 1) {
                    c9177l3 = new C9177l3(c9177l3.f51790a, 0, c9177l3.f51792c);
                } else {
                    c9214m3.m52595r();
                }
            }
            j53Var.m51107a(c9177l3.f51792c, c9177l3);
            z10 = false;
        }
        c9214m3.m52577A(j53Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: R0 */
    public final void mo49566R0() {
        this.f48107f.m52587j();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: T0 */
    public final boolean mo49567T0(boolean z10) {
        return this.f48107f.m52590m(false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: U0 */
    public final void mo49568U0(boolean z10) {
        this.f48105d = -9223372036854775807L;
        this.f48107f.m52593p(z10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: V0 */
    public final void mo49569V0(boolean z10) {
        C9214m3 c9214m3 = this.f48107f;
        if (c9214m3.m52600w()) {
            c9214m3.m52594q(z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: W0 */
    public final boolean mo49570W0(lv5 lv5Var) throws C9551v4 {
        return this.f48107f.m52589l(lv5Var, 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: X0 */
    public final void mo49571X0(long j10) {
        this.f48104c = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: Y0 */
    public final void mo49572Y0(InterfaceC9477t4 interfaceC9477t4, Executor executor) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: Z0 */
    public final void mo49573Z0(long j10, long j11) throws C9551v4 {
        this.f48107f.m52592o(j10 + this.f48104c, j11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: a1 */
    public final void mo49574a1(InterfaceC9252n3 interfaceC9252n3) {
        this.f48107f.m52596s(interfaceC9252n3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: b1 */
    public final void mo49575b1(int i10, lv5 lv5Var, long j10, int i11, List list) {
        g64.m49637h(false);
        this.f48102a = m94.m52742y(list);
        this.f48103b = lv5Var;
        C9214m3 c9214m3 = this.f48107f;
        c9214m3.m52580a(-9223372036854775807L);
        m49559a(lv5Var);
        long j11 = this.f48105d;
        long j12 = -4611686018427387904L;
        if (c9214m3.m52600w()) {
            if (j11 != -9223372036854775807L) {
                j12 = j11 + 1;
            }
        } else if (j11 != -9223372036854775807L) {
            return;
        }
        long j13 = j12;
        c9214m3.m52603z().m51107a(j13, new C9177l3(j10 + this.f48104c, i11, j13));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: c1 */
    public final void mo49576c1(float f10) {
        this.f48107f.m52597t(f10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: d1 */
    public final boolean mo49577d1(long j10, InterfaceC9514u4 interfaceC9514u4) {
        int i10;
        g64.m49637h(false);
        long j11 = j10 + this.f48104c;
        C9214m3 c9214m3 = this.f48107f;
        long jM54940b = c9214m3.m52602y().m54940b(j11);
        if (jM54940b == -9223372036854775807L || jM54940b >= c9214m3.m52601x() || (i10 = this.f48106e) >= 2) {
            if (c9214m3.m52599v()) {
                throw null;
            }
            return false;
        }
        this.f48106e = i10 + 1;
        interfaceC9514u4.mo47565p();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: e1 */
    public final void mo49578e1(int i10) {
        this.f48107f.m52598u(i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: f1 */
    public final void mo49579f1(List list) {
        if (this.f48102a.equals(list)) {
            return;
        }
        this.f48102a = m94.m52742y(list);
        lv5 lv5Var = this.f48103b;
        if (lv5Var != null) {
            m49559a(lv5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: g1 */
    public final void mo49580g1(Surface surface, sr2 sr2Var) {
        this.f48107f.m52583f(surface, sr2Var);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: i */
    public final boolean mo49581i() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: k */
    public final void mo49582k() {
        C9214m3 c9214m3 = this.f48107f;
        if (c9214m3.m52600w()) {
            c9214m3.m52585h();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9589w4
    /* JADX INFO: renamed from: p */
    public final void mo49583p() {
        C9214m3 c9214m3 = this.f48107f;
        if (c9214m3.m52600w()) {
            c9214m3.m52586i();
        }
    }
}
