package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class un0 extends an0 {

    /* JADX INFO: renamed from: a */
    public final String f58020a;

    /* JADX INFO: renamed from: b */
    public final int f58021b;

    public un0(String str, int i10) {
        this.f58020a = str;
        this.f58021b = i10;
    }

    @Override // com.google.android.gms.internal.ads.bn0
    /* JADX INFO: renamed from: G0 */
    public final int mo47159G0() throws RemoteException {
        return this.f58021b;
    }

    @Override // com.google.android.gms.internal.ads.bn0
    /* JADX INFO: renamed from: i */
    public final String mo47160i() throws RemoteException {
        return this.f58020a;
    }
}
