package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import java.lang.ref.WeakReference;
import p501o.AbstractServiceConnectionC16620e;
import p501o.C16618c;

/* JADX INFO: loaded from: classes4.dex */
public final class ii5 extends AbstractServiceConnectionC16620e {

    /* JADX INFO: renamed from: b */
    public final WeakReference f49932b;

    public ii5(d50 d50Var) {
        this.f49932b = new WeakReference(d50Var);
    }

    @Override // p501o.AbstractServiceConnectionC16620e
    /* JADX INFO: renamed from: a */
    public final void mo46827a(ComponentName componentName, C16618c c16618c) {
        d50 d50Var = (d50) this.f49932b.get();
        if (d50Var != null) {
            d50Var.m48067f(c16618c);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        d50 d50Var = (d50) this.f49932b.get();
        if (d50Var != null) {
            d50Var.m48068g();
        }
    }
}
