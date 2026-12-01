package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3119f0;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class rq4 {

    /* JADX INFO: renamed from: b */
    public static final wp4 f55759b = new wp4() { // from class: com.google.android.gms.internal.ads.qq4
        @Override // com.google.android.gms.internal.ads.wp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
            wp4 wp4Var = rq4.f55759b;
            ei4 ei4VarM50825b = ((iq4) yh4Var).m50825b();
            hh4 hh4VarM57928d = xp4.m57925a().m57928d(ei4VarM50825b.m48740c());
            if (xp4.m57925a().m57929e(ei4VarM50825b.m48740c())) {
                ax4 ax4VarMo49422a = hh4VarM57928d.mo49422a(ei4VarM50825b.m48741d());
                return new hq4(ci4.m47804a(ax4VarMo49422a.m46683f0(), ax4VarMo49422a.m46684g0(), xr4.m57961c(ax4VarMo49422a.m46687m0()), ei4VarM50825b.m48739b(), num), eh4.m48731a());
            }
            C3558d.m15416a("Creating new keys is not allowed.");
            return null;
        }
    };

    /* JADX INFO: renamed from: c */
    public static final rq4 f55760c = m55281d();

    /* JADX INFO: renamed from: a */
    public final Map f55761a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static rq4 m55280a() {
        return f55760c;
    }

    /* JADX INFO: renamed from: d */
    public static rq4 m55281d() {
        rq4 rq4Var = new rq4();
        try {
            rq4Var.m55282b(f55759b, iq4.class);
            return rq4Var;
        } catch (GeneralSecurityException e10) {
            C3119f0.m13693a("unexpected error.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m55282b(wp4 wp4Var, Class cls) throws GeneralSecurityException {
        try {
            Map map = this.f55761a;
            wp4 wp4Var2 = (wp4) map.get(cls);
            if (wp4Var2 != null && !wp4Var2.equals(wp4Var)) {
                String string = cls.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 60);
                sb2.append("Different key creator for parameters class ");
                sb2.append(string);
                sb2.append(" already inserted");
                throw new GeneralSecurityException(sb2.toString());
            }
            map.put(cls, wp4Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final gh4 m55283c(yh4 yh4Var, Integer num) throws GeneralSecurityException {
        return m55284e(yh4Var, num);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized gh4 m55284e(yh4 yh4Var, Integer num) throws GeneralSecurityException {
        wp4 wp4Var;
        wp4Var = (wp4) this.f55761a.get(yh4Var.getClass());
        if (wp4Var == null) {
            String string = yh4Var.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 86);
            sb2.append("Cannot create a new key for parameters ");
            sb2.append(string);
            sb2.append(": no key creator for this class was registered.");
            throw new GeneralSecurityException(sb2.toString());
        }
        return wp4Var.mo47011a(yh4Var, num);
    }
}
