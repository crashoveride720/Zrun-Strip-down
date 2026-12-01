package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class hq4 extends gh4 {

    /* JADX INFO: renamed from: a */
    public final ci4 f49430a;

    public hq4(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        m50418e(ci4Var, mi4Var);
        this.f49430a = ci4Var;
    }

    /* JADX INFO: renamed from: e */
    public static void m50418e(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (ci4Var.m47807d().equals(ai4.f42779c)) {
            return;
        }
        ai4 ai4VarM47807d = ci4Var.m47807d();
        ai4 ai4Var = ai4.f42778b;
        ai4VarM47807d.getClass();
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final yh4 mo46286a() {
        ci4 ci4Var = this.f49430a;
        return new gq4(ci4Var.m47805b(), ci4Var.m47808e(), null);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f49430a.m47809f();
    }

    /* JADX INFO: renamed from: c */
    public final ci4 m50419c(mi4 mi4Var) throws GeneralSecurityException {
        ci4 ci4Var = this.f49430a;
        m50418e(ci4Var, mi4Var);
        return ci4Var;
    }

    /* JADX INFO: renamed from: d */
    public final a65 m50420d() throws GeneralSecurityException {
        ci4 ci4Var = this.f49430a;
        if (ci4Var.m47808e().equals(bi4.f44493e)) {
            return a65.m46047a(new byte[0]);
        }
        if (ci4Var.m47808e().equals(bi4.f44491c)) {
            return cr4.m47904b(ci4Var.m47809f().intValue());
        }
        if (ci4Var.m47808e().equals(bi4.f44492d) || ci4Var.m47808e().equals(bi4.f44494f)) {
            return cr4.m47903a(ci4Var.m47809f().intValue());
        }
        C3558d.m15416a("Unknown output prefix type");
        return null;
    }
}
