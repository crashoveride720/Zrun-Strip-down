package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class c45 {
    /* JADX INFO: renamed from: a */
    public static hi4 m47632a(th4 th4Var, vr4 vr4Var) throws GeneralSecurityException {
        a65 a65VarM50420d;
        kr4 kr4Var = new kr4();
        for (int i10 = 0; i10 < th4Var.mo55694j(); i10++) {
            ph4 ph4VarM55691e = ((sh4) th4Var).m55691e(i10);
            if (ph4VarM55691e.m54272b().equals(ih4.f49918b)) {
                hi4 hi4Var = (hi4) vr4Var.mo55722a(ph4VarM55691e);
                gh4 gh4VarM54271a = ph4VarM55691e.m54271a();
                if (gh4VarM54271a instanceof e25) {
                    a65VarM50420d = ((e25) gh4VarM54271a).mo48508c();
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
                kr4Var.m51917a(a65VarM50420d, new a45(hi4Var, ph4VarM55691e.m54273c()));
            }
        }
        kq4 kq4Var = (kq4) th4Var.mo55688a(kq4.class);
        return new z35(kr4Var.m51918b(), (kq4Var == null || kq4Var.m51892a()) ? pq4.f54606a : vq4.m57141a().m57142b().mo53073a(th4Var, kq4Var, "public_key_verify", "verify"));
    }
}
