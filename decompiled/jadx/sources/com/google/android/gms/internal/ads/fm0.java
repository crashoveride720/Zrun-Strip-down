package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class fm0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f47654a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hm0 f47655b;

    public fm0(hm0 hm0Var, Context context) {
        this.f47654a = context;
        Objects.requireNonNull(hm0Var);
        this.f47655b = hm0Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        em0 em0VarM48276a;
        hm0 hm0Var = this.f47655b;
        WeakHashMap weakHashMapM50389b = hm0Var.m50389b();
        Context context = this.f47654a;
        gm0 gm0Var = (gm0) weakHashMapM50389b.get(context);
        if (gm0Var != null) {
            if (gm0Var.f48413a + ((Long) t50.f56792d.m53280e()).longValue() < C19070s.m92449o().mo89628b()) {
                em0VarM48276a = new dm0(context).m48276a();
            } else {
                em0VarM48276a = new dm0(context, gm0Var.f48414b).m48276a();
            }
        } else {
            em0VarM48276a = new dm0(context).m48276a();
        }
        hm0Var.m50389b().put(context, new gm0(hm0Var, em0VarM48276a));
        return em0VarM48276a;
    }
}
