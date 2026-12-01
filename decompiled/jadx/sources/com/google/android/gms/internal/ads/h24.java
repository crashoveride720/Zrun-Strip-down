package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class h24 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ j24 f49071a;

    public h24(j24 j24Var) {
        Objects.requireNonNull(j24Var);
        this.f49071a = j24Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        j24 j24Var = this.f49071a;
        synchronized (j24Var) {
            j24Var.m51091g(network);
            j24Var.m51089e(networkCapabilities);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        j24 j24Var = this.f49071a;
        synchronized (j24Var) {
            try {
                if (network.equals(j24Var.m51090f())) {
                    j24Var.m51091g(null);
                    j24Var.m51089e(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
