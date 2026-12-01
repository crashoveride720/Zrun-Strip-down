package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class yf4 extends sd4 implements Runnable {

    /* JADX INFO: renamed from: h */
    public final Runnable f60215h;

    public yf4(Runnable runnable) {
        runnable.getClass();
        this.f60215h = runnable;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        String string = this.f60215h.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 7);
        sb2.append("task=[");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f60215h.run();
        } catch (Throwable th2) {
            mo49720l(th2);
            throw th2;
        }
    }
}
