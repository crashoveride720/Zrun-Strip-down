package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class if4 extends sd4 implements Runnable {

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n f49881h;

    public if4(InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f49881h = interfaceFutureC16850n;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: m */
    public final void mo49701m() {
        this.f49881h = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f49881h;
        if (interfaceFutureC16850n == null) {
            return null;
        }
        String string = interfaceFutureC16850n.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 11);
        sb2.append("delegate=[");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f49881h;
        if (interfaceFutureC16850n != null) {
            m56107u(interfaceFutureC16850n);
        }
    }
}
