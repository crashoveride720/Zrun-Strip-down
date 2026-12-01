package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q84 extends b84 {

    /* JADX INFO: renamed from: a */
    public final Object f54863a;

    /* JADX INFO: renamed from: b */
    public int f54864b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ s84 f54865c;

    public q84(s84 s84Var, int i10) {
        Objects.requireNonNull(s84Var);
        this.f54865c = s84Var;
        this.f54863a = s84Var.m55595u(i10);
        this.f54864b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m54625a() {
        int i10 = this.f54864b;
        if (i10 != -1) {
            s84 s84Var = this.f54865c;
            if (i10 < s84Var.size() && Objects.equals(this.f54863a, s84Var.m55595u(this.f54864b))) {
                return;
            }
        }
        this.f54864b = this.f54865c.m55589o(this.f54863a);
    }

    @Override // com.google.android.gms.internal.ads.b84, java.util.Map.Entry
    public final Object getKey() {
        return this.f54863a;
    }

    @Override // com.google.android.gms.internal.ads.b84, java.util.Map.Entry
    public final Object getValue() {
        s84 s84Var = this.f54865c;
        Map mapM55583f = s84Var.m55583f();
        if (mapM55583f != null) {
            return mapM55583f.get(this.f54863a);
        }
        m54625a();
        int i10 = this.f54864b;
        if (i10 == -1) {
            return null;
        }
        return s84Var.m55596v(i10);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        s84 s84Var = this.f54865c;
        Map mapM55583f = s84Var.m55583f();
        if (mapM55583f != null) {
            return mapM55583f.put(this.f54863a, obj);
        }
        m54625a();
        int i10 = this.f54864b;
        if (i10 == -1) {
            s84Var.put(this.f54863a, obj);
            return null;
        }
        Object objM55596v = s84Var.m55596v(i10);
        s84Var.m55597w(this.f54864b, obj);
        return objM55596v;
    }
}
