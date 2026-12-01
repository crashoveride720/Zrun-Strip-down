package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class c75 extends o65 {

    /* JADX INFO: renamed from: a */
    public static final c75 f45176a = new c75();

    /* JADX INFO: renamed from: a */
    public final void m47671a(h75 h75Var, i65 i65Var) throws IOException {
        if (i65Var == null || (i65Var instanceof j65)) {
            h75Var.m50196P();
            return;
        }
        if (i65Var instanceof m65) {
            m65 m65VarM50625i = i65Var.m50625i();
            if (m65VarM50625i.zzc()) {
                h75Var.m50195F(m65VarM50625i.m52664m());
                return;
            } else if (m65VarM50625i.m52663k()) {
                h75Var.m50194D(m65VarM50625i.m52662j());
                return;
            } else {
                h75Var.m50211n(m65VarM50625i.mo50185e());
                return;
            }
        }
        if (i65Var instanceof h65) {
            h75Var.m50204g();
            Iterator it = i65Var.m50624h().iterator();
            while (it.hasNext()) {
                m47671a(h75Var, (i65) it.next());
            }
            h75Var.m50207j();
            return;
        }
        if (!(i65Var instanceof k65)) {
            C16412h0.m82600a("Couldn't write ".concat(String.valueOf(i65Var.getClass())));
            return;
        }
        h75Var.m50208k();
        for (Map.Entry entry : i65Var.m50623g().m51678m()) {
            h75Var.m50210m((String) entry.getKey());
            m47671a(h75Var, (i65) entry.getValue());
        }
        h75Var.m50209l();
    }
}
