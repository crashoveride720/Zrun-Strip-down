package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ku4 {
    /* JADX INFO: renamed from: a */
    public static xh4 m51986a(th4 th4Var, vr4 vr4Var) throws GeneralSecurityException {
        lq4 lq4Var;
        lq4 lq4VarMo53073a;
        a65 a65VarM50420d;
        if (!fs4.m49442d(th4Var)) {
            C3558d.m15416a("keyset doesn't contain a valid primary key");
            return null;
        }
        kr4 kr4Var = new kr4();
        for (int i10 = 0; i10 < th4Var.mo55694j(); i10++) {
            ph4 ph4VarM55691e = ((sh4) th4Var).m55691e(i10);
            if (ph4VarM55691e.m54272b().equals(ih4.f49918b)) {
                xh4 xh4Var = (xh4) vr4Var.mo55722a(ph4VarM55691e);
                gh4 gh4VarM54271a = ph4VarM55691e.m54271a();
                if (gh4VarM54271a instanceof et4) {
                    a65VarM50420d = ((et4) gh4VarM54271a).mo48856c();
                } else {
                    if (!(gh4VarM54271a instanceof hq4)) {
                        String name = gh4VarM54271a.getClass().getName();
                        String strValueOf = String.valueOf(gh4VarM54271a.mo46286a());
                        StringBuilder sb2 = new StringBuilder(name.length() + 59 + strValueOf.length());
                        sb2.append("Cannot get output prefix for key of class ");
                        sb2.append(name);
                        sb2.append(" with parameters ");
                        sb2.append(strValueOf);
                        throw new GeneralSecurityException(sb2.toString());
                    }
                    a65VarM50420d = ((hq4) gh4VarM54271a).m50420d();
                }
                kr4Var.m51917a(a65VarM50420d, new iu4(xh4Var, ph4VarM55691e.m54273c()));
            }
        }
        kq4 kq4Var = (kq4) th4Var.mo55688a(kq4.class);
        if (kq4Var == null || kq4Var.m51892a()) {
            lq4Var = pq4.f54606a;
            lq4VarMo53073a = lq4Var;
        } else {
            mq4 mq4VarM57142b = vq4.m57141a().m57142b();
            lq4 lq4VarMo53073a2 = mq4VarM57142b.mo53073a(th4Var, kq4Var, "mac", "compute");
            lq4VarMo53073a = mq4VarM57142b.mo53073a(th4Var, kq4Var, "mac", "verify");
            lq4Var = lq4VarMo53073a2;
        }
        sh4 sh4Var = (sh4) th4Var;
        return new ju4(new iu4((xh4) vr4Var.mo55722a(sh4Var.m55690d()), sh4Var.m55690d().m54273c()), kr4Var.m51918b(), lq4Var, lq4VarMo53073a, null);
    }
}
