package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class jh4 {

    /* JADX INFO: renamed from: a */
    public final yh4 f50823a;

    public jh4(yh4 yh4Var) {
        this.f50823a = yh4Var;
    }

    /* JADX INFO: renamed from: a */
    public static jh4 m51363a(yh4 yh4Var) throws GeneralSecurityException {
        return new jh4(yh4Var);
    }

    /* JADX INFO: renamed from: b */
    public final dx4 m51364b() {
        try {
            yh4 yh4Var = this.f50823a;
            ei4 ei4VarM50825b = yh4Var instanceof iq4 ? ((iq4) yh4Var).m50825b() : br4.m47229a().m47239k(yh4Var);
            cx4 cx4VarM48420i0 = dx4.m48420i0();
            cx4VarM48420i0.m47977A(ei4VarM50825b.m48740c());
            cx4VarM48420i0.m47978B(ei4VarM50825b.m48741d());
            cx4VarM48420i0.m47979C(xr4.m57963e(ei4VarM50825b.m48739b()));
            return (dx4) cx4VarM48420i0.m48133v();
        } catch (GeneralSecurityException e10) {
            throw new es4("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(this.f50823a)), e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final yh4 m51365c() throws GeneralSecurityException {
        yh4 yh4Var = this.f50823a;
        return yh4Var != null ? yh4Var : pi4.m54288b(m51364b().m51687e(), li4.m52300a());
    }
}
