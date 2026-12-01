package p722x6;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: renamed from: x6.e */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"MissingPermission"})
public final class C20075e implements InterfaceC20074d {

    /* JADX INFO: renamed from: c */
    public final ConnectivityManager f99636c;

    public C20075e(ConnectivityManager connectivityManager) {
        this.f99636c = connectivityManager;
    }

    @Override // p722x6.InterfaceC20074d
    /* JADX INFO: renamed from: b */
    public boolean mo95192b() {
        NetworkCapabilities networkCapabilities = this.f99636c.getNetworkCapabilities(this.f99636c.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }
}
