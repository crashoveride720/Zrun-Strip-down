package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ds0 implements Runnable {
    public ds0(fs0 fs0Var) {
        Objects.requireNonNull(fs0Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.myLooper().quit();
    }
}
