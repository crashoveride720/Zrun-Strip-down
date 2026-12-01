package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class jl2 {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f50881a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final xz1 f50882b;

    public jl2(xz1 xz1Var) {
        this.f50882b = xz1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m51390a(String str) {
        try {
            this.f50881a.put(str, this.f50882b.m58022b(str));
        } catch (RemoteException e10) {
            C21183m1.m98903l("Couldn't create RTB adapter : ", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final ji0 m51391b(String str) {
        ConcurrentHashMap concurrentHashMap = this.f50881a;
        if (concurrentHashMap.containsKey(str)) {
            return (ji0) concurrentHashMap.get(str);
        }
        return null;
    }
}
