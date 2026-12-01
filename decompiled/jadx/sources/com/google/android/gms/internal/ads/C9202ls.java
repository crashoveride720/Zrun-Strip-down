package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ls */
/* JADX INFO: loaded from: classes4.dex */
public final class C9202ls extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9239ms f52161a;

    public C9202ls(C9239ms c9239ms) {
        Objects.requireNonNull(c9239ms);
        this.f52161a = c9239ms;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        synchronized (C9239ms.class) {
            this.f52161a.m53099d(networkCapabilities);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        synchronized (C9239ms.class) {
            this.f52161a.m53099d(null);
        }
    }
}
