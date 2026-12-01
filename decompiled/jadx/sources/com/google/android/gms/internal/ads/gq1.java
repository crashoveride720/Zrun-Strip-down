package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class gq1 implements j91 {

    /* JADX INFO: renamed from: a */
    public final Map f48465a;

    /* JADX INFO: renamed from: b */
    public final Map f48466b;

    /* JADX INFO: renamed from: c */
    public final Map f48467c;

    /* JADX INFO: renamed from: d */
    public final gi5 f48468d;

    /* JADX INFO: renamed from: e */
    public final qs1 f48469e;

    public gq1(Map map, Map map2, Map map3, gi5 gi5Var, qs1 qs1Var) {
        this.f48465a = map;
        this.f48466b = map2;
        this.f48467c = map3;
        this.f48468d = gi5Var;
        this.f48469e = qs1Var;
    }

    @Override // com.google.android.gms.internal.ads.j91
    /* JADX INFO: renamed from: a */
    public final ef2 mo49835a(int i10, String str) {
        ef2 ef2VarMo49835a;
        ef2 ef2Var = (ef2) this.f48465a.get(str);
        if (ef2Var != null) {
            return ef2Var;
        }
        if (i10 != 1) {
            if (i10 != 4) {
                return null;
            }
            mh2 mh2Var = (mh2) this.f48467c.get(str);
            if (mh2Var != null) {
                return o91.m53763a(mh2Var);
            }
            ef2VarMo49835a = (ef2) this.f48466b.get(str);
            if (ef2VarMo49835a == null) {
                return null;
            }
        } else if (this.f48469e.m54828d() == null || (ef2VarMo49835a = ((j91) this.f48468d.mo45900p()).mo49835a(i10, str)) == null) {
            return null;
        }
        return o91.m53764b(ef2VarMo49835a);
    }
}
