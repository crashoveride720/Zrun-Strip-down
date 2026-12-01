package com.baidu.tts;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: renamed from: com.baidu.tts.r4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8095r4 extends AbstractC7985a5 {

    /* JADX INFO: renamed from: c */
    public EnumC8105t2 f39216c;

    /* JADX INFO: renamed from: d */
    public int f39217d = 0;

    /* JADX INFO: renamed from: a */
    public C8008e0 f39214a = new C8008e0();

    /* JADX INFO: renamed from: b */
    public C8001d0.b f39215b = new C8001d0.b();

    /* JADX INFO: renamed from: b */
    public void m43024b() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        C8026g4 c8026g4M42927a = C8026g4.m42927a();
        boolean z10 = false;
        c8026g4M42927a.f38849c = false;
        c8026g4M42927a.f38847a = 0;
        c8026g4M42927a.f38848b = 0;
        Context contextM42905c = C8011e3.m42903e().m42905c();
        if (contextM42905c != null && (activeNetworkInfo = (connectivityManager = (ConnectivityManager) contextM42905c.getSystemService("connectivity")).getActiveNetworkInfo()) != null) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            String str = C8026g4.f38845d;
            LoggerProxy.m42870d(str, "updateNetworkStatus networkCapabilities = " + networkCapabilities);
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                z10 = true;
            }
            c8026g4M42927a.f38849c = z10;
            if (z10) {
                c8026g4M42927a.f38847a = activeNetworkInfo.getType();
                c8026g4M42927a.f38848b = activeNetworkInfo.getSubtype();
            }
            LoggerProxy.m42870d(str, "updateNetworkStatus mIsConnected = " + c8026g4M42927a.f38849c + " , mNetworkType = " + c8026g4M42927a.f38847a + " , mNetworkSubtype = " + c8026g4M42927a.f38848b);
        }
        this.f39217d = C8026g4.m42927a().m42928b();
    }

    /* JADX INFO: renamed from: c */
    public String m43025c() {
        String str;
        String str2;
        C8008e0 c8008e0 = this.f39214a;
        if (c8008e0 == null || (str = c8008e0.f38729g) == null) {
            str = null;
        }
        C8001d0.b bVar = this.f39215b;
        return (bVar == null || (str2 = bVar.f39267f) == null) ? str : str2;
    }
}
