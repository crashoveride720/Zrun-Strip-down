package com.google.android.gms.internal.ads;

import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class y35 {
    /* JADX INFO: renamed from: a */
    public static gi4 m58120a(th4 th4Var, vr4 vr4Var) throws GeneralSecurityException {
        if (!fs4.m49442d(th4Var)) {
            C3558d.m15416a("keyset doesn't contain a valid primary key");
            return null;
        }
        kq4 kq4Var = (kq4) th4Var.mo55688a(kq4.class);
        lq4 lq4VarMo53073a = (kq4Var == null || kq4Var.m51892a()) ? pq4.f54606a : vq4.m57141a().m57142b().mo53073a(th4Var, kq4Var, "public_key_sign", HttpConstants.SIGN);
        sh4 sh4Var = (sh4) th4Var;
        return new w35(new x35((gi4) vr4Var.mo55722a(sh4Var.m55690d()), sh4Var.m55690d().m54273c()), lq4VarMo53073a);
    }
}
