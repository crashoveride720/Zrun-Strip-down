package com.google.android.gms.internal.ads;

import ae.C0201u;
import ae.C0202v;
import ae.EnumC0200t;
import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class nd3 {

    /* JADX INFO: renamed from: a */
    public final Context f53263a;

    /* JADX INFO: renamed from: b */
    public final Executor f53264b;

    /* JADX INFO: renamed from: c */
    public final uf4 f53265c;

    /* JADX INFO: renamed from: d */
    public final C0201u f53266d;

    /* JADX INFO: renamed from: e */
    public final fd3 f53267e;

    /* JADX INFO: renamed from: f */
    public final kb3 f53268f;

    /* JADX INFO: renamed from: g */
    public final iy0 f53269g;

    public nd3(Context context, Executor executor, uf4 uf4Var, C0201u c0201u, fd3 fd3Var, kb3 kb3Var, iy0 iy0Var) {
        this.f53263a = context;
        this.f53264b = executor;
        this.f53265c = uf4Var;
        this.f53266d = c0201u;
        this.f53267e = fd3Var;
        this.f53268f = kb3Var;
        this.f53269g = iy0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m53394a(List list, C0202v c0202v) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m53395b((String) it.next(), c0202v, null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m53395b(final String str, C0202v c0202v, hb3 hb3Var, ih1 ih1Var) {
        InterfaceFutureC16850n interfaceFutureC16850nSubmit;
        xa3 xa3VarM57782f = null;
        if (kb3.m51760a() && ((Boolean) x50.f59553d.m53280e()).booleanValue()) {
            xa3VarM57782f = xa3.m57782f(this.f53263a, 14);
            xa3VarM57782f.mo48174k();
        }
        if (c0202v != null) {
            interfaceFutureC16850nSubmit = new ed3(c0202v.m924a(), this.f53266d, this.f53265c, this.f53267e, this.f53269g).m48672a(str);
        } else {
            interfaceFutureC16850nSubmit = this.f53265c.submit(new Callable() { // from class: com.google.android.gms.internal.ads.md3
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f52566a.m53396c(str);
                }
            });
        }
        jf4.m51336s(interfaceFutureC16850nSubmit, new ld3(this, xa3VarM57782f, hb3Var, ih1Var), this.f53264b);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC0200t m53396c(String str) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44198wa)).booleanValue() || (!C19070s.m92441g().m98855S(str) && !C19070s.m92441g().m98856T(str))) {
            return this.f53266d.m919b(str, null);
        }
        String strM50972b = this.f53269g.m50972b();
        HashMap map = new HashMap();
        if (strM50972b != null) {
            map.put((String) C19327a0.m93451c().m58502d(b40.f44216xa), strM50972b);
        }
        return this.f53266d.m919b(str, map);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0201u m53397d() {
        return this.f53266d;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ kb3 m53398e() {
        return this.f53268f;
    }
}
