package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ti4 implements ch4 {
    @Override // com.google.android.gms.internal.ads.ch4
    /* JADX INFO: renamed from: b */
    public final Object mo47783b(th4 th4Var, Class cls) throws GeneralSecurityException {
        if (cls == zg4.class) {
            return cls.cast(fo4.m49408a(th4Var, new vr4() { // from class: com.google.android.gms.internal.ads.si4
                @Override // com.google.android.gms.internal.ads.vr4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo55722a(ph4 ph4Var) throws GeneralSecurityException {
                    gh4 gh4VarM54271a = ph4Var.m54271a();
                    if (gh4VarM54271a instanceof aj4) {
                        return u45.m56417b((aj4) gh4VarM54271a);
                    }
                    if (gh4VarM54271a instanceof tj4) {
                        return h45.m50166b((tj4) gh4VarM54271a);
                    }
                    if (gh4VarM54271a instanceof ck4) {
                        return vo4.m57057b((ck4) gh4VarM54271a);
                    }
                    if (gh4VarM54271a instanceof lj4) {
                        return g45.m49594b((lj4) gh4VarM54271a);
                    }
                    if (gh4VarM54271a instanceof lk4) {
                        lk4 lk4Var = (lk4) gh4VarM54271a;
                        return on4.m53948d() ? on4.m53946b(lk4Var) : m45.m52650b(lk4Var);
                    }
                    if (gh4VarM54271a instanceof hm4) {
                        hm4 hm4Var = (hm4) gh4VarM54271a;
                        return on4.m53948d() ? no4.m53539b(hm4Var) : z55.m58527b(hm4Var);
                    }
                    if (gh4VarM54271a instanceof bm4) {
                        return go4.m49814b((bm4) gh4VarM54271a);
                    }
                    throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(gh4VarM54271a.getClass())));
                }
            }));
        }
        C3558d.m15416a("AeadConfigurationV1 can only create AEADs");
        return null;
    }
}
