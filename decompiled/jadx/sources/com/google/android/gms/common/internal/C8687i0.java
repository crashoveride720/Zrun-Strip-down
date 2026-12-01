package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8687i0 extends Exception {

    /* JADX INFO: renamed from: a */
    public final ConnectionResult f42331a;

    public C8687i0(ConnectionResult connectionResult) {
        C8690k.m45790b(connectionResult.hasResolution(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f42331a = connectionResult;
    }
}
