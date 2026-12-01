package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class y62 {

    /* JADX INFO: renamed from: a */
    public final Context f60123a;

    /* JADX INFO: renamed from: b */
    public AbstractC9453si f60124b;

    public y62(Context context) {
        this.f60123a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m58140a() {
        this.f60124b = C9416ri.m55125a(this.f60123a);
    }

    /* JADX INFO: renamed from: b */
    public final void m58141b(InterfaceC9714zi interfaceC9714zi) {
        this.f60124b.mo55697b(interfaceC9714zi);
    }

    /* JADX INFO: renamed from: c */
    public final void m58142c() {
        this.f60124b.mo55698c();
    }

    /* JADX INFO: renamed from: d */
    public final C8784aj m58143d() {
        try {
            AbstractC9453si abstractC9453si = this.f60124b;
            if (abstractC9453si == null || !abstractC9453si.mo55696a()) {
                return null;
            }
            return abstractC9453si.mo55699d();
        } catch (RemoteException unused) {
            return null;
        }
    }
}
