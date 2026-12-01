package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9451sg {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9293o7 f56419a;

    /* JADX INFO: renamed from: b */
    public final SparseArray f56420b = new SparseArray();

    /* JADX INFO: renamed from: c */
    public final SparseArray f56421c = new SparseArray();

    /* JADX INFO: renamed from: d */
    public final byte[] f56422d;

    /* JADX INFO: renamed from: e */
    public int f56423e;

    /* JADX INFO: renamed from: f */
    public long f56424f;

    /* JADX INFO: renamed from: g */
    public long f56425g;

    /* JADX INFO: renamed from: h */
    public boolean f56426h;

    /* JADX INFO: renamed from: i */
    public long f56427i;

    /* JADX INFO: renamed from: j */
    public long f56428j;

    /* JADX INFO: renamed from: k */
    public boolean f56429k;

    /* JADX INFO: renamed from: l */
    public boolean f56430l;

    public C9451sg(InterfaceC9293o7 interfaceC9293o7, boolean z10, boolean z11) {
        this.f56419a = interfaceC9293o7;
        byte[] bArr = new byte[128];
        this.f56422d = bArr;
        new ud4(bArr, 0, 0);
        this.f56426h = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m55654a(f44 f44Var) {
        this.f56420b.append(f44Var.f47327d, f44Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m55655b(e34 e34Var) {
        this.f56421c.append(e34Var.f46710a, e34Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m55656c() {
        this.f56426h = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m55657d(long j10, int i10, long j11, boolean z10) {
        this.f56423e = i10;
        this.f56425g = j11;
        this.f56424f = j10;
        this.f56430l = z10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    public final boolean m55658e(long j10, int i10, boolean z10) {
        boolean z11 = false;
        if (this.f56423e == 9) {
            if (z10 && this.f56426h) {
                long j11 = this.f56424f;
                int i11 = i10 + ((int) (j10 - j11));
                long j12 = this.f56428j;
                if (j12 != -9223372036854775807L) {
                    long j13 = this.f56427i;
                    if (j11 != j13) {
                        this.f56419a.mo47479e(j12, this.f56429k ? 1 : 0, (int) (j11 - j13), i11, null);
                    }
                }
            }
            this.f56427i = this.f56424f;
            this.f56428j = this.f56425g;
            this.f56429k = false;
            this.f56426h = true;
        }
        boolean z12 = this.f56430l;
        boolean z13 = this.f56429k;
        int i12 = this.f56423e;
        if (i12 == 5 || (z12 && i12 == 1)) {
            z11 = true;
        }
        boolean z14 = z13 | z11;
        this.f56429k = z14;
        this.f56423e = 24;
        return z14;
    }
}
