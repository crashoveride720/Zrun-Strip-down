package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ti */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC9491ti implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9714zi f57033a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9677yi f57034b;

    public /* synthetic */ ServiceConnectionC9491ti(C9677yi c9677yi, InterfaceC9714zi interfaceC9714zi, byte[] bArr) {
        Objects.requireNonNull(c9677yi);
        this.f57034b = c9677yi;
        this.f57033a = interfaceC9714zi;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C8822bj.m47006a("InstallReferrerClient", "Install Referrer service connected.");
        C9677yi c9677yi = this.f57034b;
        c9677yi.m58240f(AbstractBinderC9058hw.m50463a6(iBinder));
        c9677yi.m58239e(2);
        this.f57033a.mo46056a(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C8822bj.m47007b("InstallReferrerClient", "Install Referrer service disconnected.");
        C9677yi c9677yi = this.f57034b;
        c9677yi.m58240f(null);
        c9677yi.m58239e(0);
    }
}
