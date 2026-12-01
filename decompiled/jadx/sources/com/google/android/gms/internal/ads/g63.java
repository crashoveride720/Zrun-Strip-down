package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class g63 {

    /* JADX INFO: renamed from: a */
    public final z43 f48166a;

    /* JADX INFO: renamed from: b */
    public final c53 f48167b;

    /* JADX INFO: renamed from: c */
    public final nd3 f48168c;

    /* JADX INFO: renamed from: d */
    public final fd3 f48169d;

    /* JADX INFO: renamed from: e */
    public final hb3 f48170e;

    /* JADX INFO: renamed from: f */
    public final r41 f48171f;

    public g63(nd3 nd3Var, fd3 fd3Var, z43 z43Var, c53 c53Var, r41 r41Var, hb3 hb3Var) {
        this.f48166a = z43Var;
        this.f48167b = c53Var;
        this.f48168c = nd3Var;
        this.f48169d = fd3Var;
        this.f48171f = r41Var;
        this.f48170e = hb3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m49627a(List list, ih1 ih1Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m49629c((String) it.next(), 2, ih1Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m49628b(List list, int i10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            jf4.m51336s((((Boolean) C19327a0.m93451c().m58502d(b40.f43617Pb)).booleanValue() && r41.m54950c(str)) ? this.f48171f.m54952b(str, C19466x.m93629h()) : jf4.m51318a(str), new f63(this, i10), kq0.f51517a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49629c(String str, int i10, ih1 ih1Var) {
        z43 z43Var = this.f48166a;
        if (z43Var.f60758i0) {
            this.f48169d.m49194a(str, this.f48167b.f45117b, i10);
            return;
        }
        this.f48168c.m53395b(str, z43Var.f60788x0, this.f48170e, ih1Var);
    }
}
