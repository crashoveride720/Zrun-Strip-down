package p722x6;

import android.content.Context;
import android.net.ConnectivityManager;
import p402j1.C14715a;
import p749y6.C20559f;

/* JADX INFO: renamed from: x6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C20076f {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC20074d m95194a(Context context) {
        Context applicationContext = context.getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) C14715a.m76427h(applicationContext, ConnectivityManager.class);
        if (connectivityManager == null || !C20559f.m96977b(applicationContext, "android.permission.ACCESS_NETWORK_STATE")) {
            return InterfaceC20074d.f99634b;
        }
        try {
            return new C20075e(connectivityManager);
        } catch (Exception unused) {
            return InterfaceC20074d.f99634b;
        }
    }
}
