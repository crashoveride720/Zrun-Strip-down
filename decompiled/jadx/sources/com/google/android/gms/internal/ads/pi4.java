package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class pi4 {
    /* JADX INFO: renamed from: a */
    public static byte[] m54287a(yh4 yh4Var, ch4 ch4Var) throws GeneralSecurityException {
        di4 di4Var = (di4) ch4Var.mo47782a(di4.class);
        if (di4Var == null) {
            C3558d.m15416a("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
            return null;
        }
        ei4 ei4VarMo47268b = di4Var.mo47268b(yh4Var);
        cx4 cx4VarM48420i0 = dx4.m48420i0();
        cx4VarM48420i0.m47977A(ei4VarMo47268b.m48740c());
        cx4VarM48420i0.m47978B(ei4VarMo47268b.m48741d());
        cx4VarM48420i0.m47979C(xr4.m57963e(ei4VarMo47268b.m48739b()));
        return ((dx4) cx4VarM48420i0.m48133v()).m51687e();
    }

    /* JADX INFO: renamed from: b */
    public static yh4 m54288b(byte[] bArr, ch4 ch4Var) throws GeneralSecurityException {
        di4 di4Var = (di4) ch4Var.mo47782a(di4.class);
        if (di4Var == null) {
            C3558d.m15416a("Provided configuration cannot be used to parse ProtoParametersFormat.");
            return null;
        }
        try {
            dx4 dx4VarM48419h0 = dx4.m48419h0(bArr, t85.m56047b());
            return di4Var.mo47270d(ei4.m48738a(dx4VarM48419h0.m48424f0(), xr4.m57962d(dx4VarM48419h0.m48428o0()), dx4VarM48419h0.m48425g0()));
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }
}
