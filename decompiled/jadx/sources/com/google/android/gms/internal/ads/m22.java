package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class m22 implements ja3 {

    /* JADX INFO: renamed from: b */
    public final e22 f52377b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18466e f52378c;

    /* JADX INFO: renamed from: a */
    public final Map f52376a = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map f52379d = new HashMap();

    public m22(e22 e22Var, Set set, InterfaceC18466e interfaceC18466e) {
        this.f52377b = e22Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            l22 l22Var = (l22) it.next();
            this.f52379d.put(l22Var.m52127c(), l22Var);
        }
        this.f52378c = interfaceC18466e;
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: E */
    public final void mo51092E(ca3 ca3Var, String str) {
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: J */
    public final void mo51093J(ca3 ca3Var, String str) {
        Map map = this.f52376a;
        if (map.containsKey(ca3Var)) {
            long jMo89627a = this.f52378c.mo89627a() - ((Long) map.get(ca3Var)).longValue();
            this.f52377b.m48499c().put("task.".concat(String.valueOf(str)), "s.".concat(String.valueOf(Long.toString(jMo89627a))));
        }
        if (this.f52379d.containsKey(ca3Var)) {
            m52574a(ca3Var, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: K */
    public final void mo51094K(ca3 ca3Var, String str, Throwable th2) {
        Map map = this.f52376a;
        if (map.containsKey(ca3Var)) {
            long jMo89627a = this.f52378c.mo89627a() - ((Long) map.get(ca3Var)).longValue();
            this.f52377b.m48499c().put("task.".concat(String.valueOf(str)), "f.".concat(String.valueOf(Long.toString(jMo89627a))));
        }
        if (this.f52379d.containsKey(ca3Var)) {
            m52574a(ca3Var, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m52574a(ca3 ca3Var, boolean z10) {
        l22 l22Var = (l22) this.f52379d.get(ca3Var);
        if (l22Var == null) {
            return;
        }
        String str = true != z10 ? "f." : "s.";
        Map map = this.f52376a;
        ca3 ca3VarM52126b = l22Var.m52126b();
        if (map.containsKey(ca3VarM52126b)) {
            long jMo89627a = this.f52378c.mo89627a() - ((Long) map.get(ca3VarM52126b)).longValue();
            e22 e22Var = this.f52377b;
            String strM52125a = l22Var.m52125a();
            Map mapM48499c = e22Var.m48499c();
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo89627a).length() + 2);
            sb2.append(str);
            sb2.append(jMo89627a);
            mapM48499c.put("label.".concat(strM52125a), sb2.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: n */
    public final void mo51096n(ca3 ca3Var, String str) {
        this.f52376a.put(ca3Var, Long.valueOf(this.f52378c.mo89627a()));
    }
}
