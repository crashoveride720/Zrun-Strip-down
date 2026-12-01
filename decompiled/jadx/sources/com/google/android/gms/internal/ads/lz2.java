package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.Executor;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class lz2 implements sh5 {
    /* JADX INFO: renamed from: a */
    public static zw2 m52557a(Context context, lp0 lp0Var, mp0 mp0Var, Object obj, dy2 dy2Var, xy2 xy2Var, lh5 lh5Var, lh5 lh5Var2, lh5 lh5Var3, lh5 lh5Var4, lh5 lh5Var5, lh5 lh5Var6, lh5 lh5Var7, Executor executor, hb3 hb3Var) {
        HashSet hashSet = new HashSet();
        hashSet.add((qy2) obj);
        hashSet.add(dy2Var);
        hashSet.add(xy2Var);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43782Z6)).booleanValue()) {
            hashSet.add((ww2) lh5Var.m52294p());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43800a7)).booleanValue()) {
            hashSet.add((ww2) lh5Var2.m52294p());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43836c7)).booleanValue()) {
            hashSet.add((ww2) lh5Var4.m52294p());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43854d7)).booleanValue()) {
            hashSet.add((ww2) lh5Var5.m52294p());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43923h4)).booleanValue()) {
            hashSet.add((ww2) lh5Var7.m52294p());
        }
        return new zw2(context, executor, hashSet, hb3Var);
    }
}
