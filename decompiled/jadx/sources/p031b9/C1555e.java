package p031b9;

import android.content.Context;
import android.util.Log;
import p402j1.C14715a;

/* JADX INFO: renamed from: b9.e */
/* JADX INFO: loaded from: classes3.dex */
public class C1555e implements InterfaceC1553c {
    @Override // p031b9.InterfaceC1553c
    /* JADX INFO: renamed from: a */
    public InterfaceC1552b mo8173a(Context context, InterfaceC1552b.a aVar) {
        boolean z10 = C14715a.m76420a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z10 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z10 ? new C1554d(context, aVar) : new C1564n();
    }
}
