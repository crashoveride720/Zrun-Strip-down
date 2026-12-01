package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aw */
/* JADX INFO: loaded from: classes3.dex */
public final class C8370aw {

    /* JADX INFO: renamed from: a */
    public final AbstractC8404cb f40621a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8368au f40622b;

    public C8370aw(InterfaceC8368au interfaceC8368au, AbstractC8404cb abstractC8404cb) {
        interfaceC8368au.getClass();
        abstractC8404cb.getClass();
        this.f40622b = interfaceC8368au;
        this.f40621a = abstractC8404cb;
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m44301a() {
        AbstractC8404cb abstractC8404cb = this.f40621a;
        if (abstractC8404cb instanceof AbstractC8404cb.a) {
            return Boolean.valueOf(((AbstractC8404cb.a) abstractC8404cb).f40885b);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m44302b() {
        AbstractC8404cb abstractC8404cb = this.f40621a;
        if (abstractC8404cb instanceof AbstractC8404cb.g) {
            return Integer.valueOf(((AbstractC8404cb.g) abstractC8404cb).f40890b);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Long m44303c() {
        AbstractC8404cb abstractC8404cb = this.f40621a;
        if (abstractC8404cb instanceof AbstractC8404cb.h) {
            return Long.valueOf(((AbstractC8404cb.h) abstractC8404cb).f40891b);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Long m44304d() {
        AbstractC8404cb abstractC8404cb = this.f40621a;
        if (!(abstractC8404cb instanceof AbstractC8404cb.i) || ((AbstractC8404cb.i) abstractC8404cb).m44431a()) {
            return null;
        }
        return Long.valueOf(((AbstractC8404cb.i) this.f40621a).f40892b);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m44305e() {
        AbstractC8404cb abstractC8404cb = this.f40621a;
        return (abstractC8404cb instanceof AbstractC8404cb.i) && !((AbstractC8404cb.i) abstractC8404cb).m44431a();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC8369av m44306f() {
        AbstractC8404cb abstractC8404cb = this.f40621a;
        if (!(abstractC8404cb instanceof AbstractC8404cb.i) || ((AbstractC8404cb.i) abstractC8404cb).m44431a()) {
            return null;
        }
        return this.f40622b.mo44248a(((AbstractC8404cb.i) this.f40621a).f40892b);
    }

    /* JADX INFO: renamed from: g */
    public final String m44307g() {
        AbstractC8369av abstractC8369avMo44250b;
        AbstractC8369av.c cVarM44259e;
        AbstractC8404cb abstractC8404cb = this.f40621a;
        if (!(abstractC8404cb instanceof AbstractC8404cb.i) || ((AbstractC8404cb.i) abstractC8404cb).m44431a() || (abstractC8369avMo44250b = this.f40622b.mo44250b(((AbstractC8404cb.i) this.f40621a).f40892b)) == null || (cVarM44259e = abstractC8369avMo44250b.m44259e()) == null) {
            return null;
        }
        return cVarM44259e.m44291m();
    }
}
