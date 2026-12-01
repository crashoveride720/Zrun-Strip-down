package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class j24 implements t14, qr3 {

    /* JADX INFO: renamed from: a */
    public final Context f50599a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f50600b;

    /* JADX INFO: renamed from: c */
    public NetworkCapabilities f50601c = null;

    /* JADX INFO: renamed from: d */
    public Network f50602d = null;

    public j24(Context context, ExecutorService executorService) {
        this.f50599a = context;
        this.f50600b = executorService;
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: a */
    public final void mo49039a(Map map) {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0035 A[Catch: all -> 0x0019, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x000a, B:9:0x000e, B:11:0x0015, B:15:0x001b, B:17:0x0024, B:19:0x0028, B:21:0x0031, B:23:0x0035), top: B:34:0x000a }] */
    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: b */
    public final void mo49040b(Map map) {
        NetworkCapabilities networkCapabilities;
        long j10;
        synchronized (this) {
            networkCapabilities = this.f50601c;
        }
        map.put("ntc", networkCapabilities);
        synchronized (this) {
            try {
                NetworkCapabilities networkCapabilities2 = this.f50601c;
                if (networkCapabilities2 != null) {
                    if (networkCapabilities2.hasTransport(4)) {
                        j10 = 2;
                    } else if (this.f50601c.hasTransport(1)) {
                        j10 = 1;
                    } else {
                        j10 = this.f50601c.hasTransport(0) ? 0L : -1L;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        map.put("nt", Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: c */
    public final void mo49041c(Map map, Context context, View view) {
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m51088d() {
        h24 h24Var = new h24(this);
        try {
            Object systemService = this.f50599a.getSystemService("connectivity");
            if (systemService == null) {
                throw null;
            }
            ((ConnectivityManager) systemService).registerDefaultNetworkCallback(h24Var);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m51089e(NetworkCapabilities networkCapabilities) {
        this.f50601c = networkCapabilities;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Network m51090f() {
        return this.f50602d;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m51091g(Network network) {
        this.f50602d = network;
    }

    @Override // com.google.android.gms.internal.ads.qr3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46564k() {
        return jf4.m51322e(new Runnable() { // from class: com.google.android.gms.internal.ads.i24
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f49729a.m51088d();
            }
        }, this.f50600b);
    }
}
