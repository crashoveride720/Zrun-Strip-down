package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class c23 {
    /* JADX INFO: renamed from: a */
    public static void m47563a(AtomicReference atomicReference, b23 b23Var) {
        Object obj = atomicReference.get();
        if (obj == null) {
            return;
        }
        try {
            b23Var.mo46018a(obj);
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i11 = C21183m1.f102850b;
            C0195o.m908g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }
}
