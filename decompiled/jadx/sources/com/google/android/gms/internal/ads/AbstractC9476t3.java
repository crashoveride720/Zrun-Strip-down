package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.t3 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9476t3 implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a */
    public final Choreographer f56767a;

    /* JADX INFO: renamed from: b */
    public final DisplayManager f56768b;

    /* JADX INFO: renamed from: c */
    public volatile long f56769c = -9223372036854775807L;

    /* JADX INFO: renamed from: d */
    public volatile long f56770d = -9223372036854775807L;

    public /* synthetic */ AbstractC9476t3(Choreographer choreographer, DisplayManager displayManager, byte[] bArr) {
        this.f56767a = choreographer;
        this.f56768b = displayManager;
    }

    /* JADX INFO: renamed from: a */
    public void mo46814a() {
        this.f56768b.registerDisplayListener(this, m93.m52683D(null));
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo46815b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i10) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i10) {
    }
}
