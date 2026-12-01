package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class vb5 extends tb5 {
    /* JADX INFO: renamed from: i */
    public static final void m56918i(ub5 ub5Var, int i10, long j10) {
        ub5Var.m56508k(i10 << 3, Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: j */
    public static final ub5 m56919j(Object obj) {
        l95 l95Var = (l95) obj;
        ub5 ub5Var = l95Var.zzt;
        if (ub5Var != ub5.m56498a()) {
            return ub5Var;
        }
        ub5 ub5VarM56499b = ub5.m56499b();
        l95Var.zzt = ub5VarM56499b;
        return ub5VarM56499b;
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo56084a(Object obj, int i10, long j10) {
        m56918i((ub5) obj, i10, j10);
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo56085b(Object obj, int i10, int i11) {
        ((ub5) obj).m56508k((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo56086c(Object obj, int i10, long j10) {
        ((ub5) obj).m56508k((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void mo56087d(Object obj, int i10, c85 c85Var) {
        ((ub5) obj).m56508k((i10 << 3) | 2, c85Var);
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ void mo56088e(Object obj, int i10, Object obj2) {
        ((ub5) obj).m56508k((i10 << 3) | 3, (ub5) obj2);
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object mo56089f() {
        return ub5.m56499b();
    }

    @Override // com.google.android.gms.internal.ads.tb5
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object mo56090g(Object obj) {
        ub5 ub5Var = (ub5) obj;
        ub5Var.m56501d();
        return ub5Var;
    }
}
