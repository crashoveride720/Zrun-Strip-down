package com.google.android.gms.internal.ads;

import android.view.ViewTreeObserver;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fg3 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public fg3(gg3 gg3Var) {
        Objects.requireNonNull(gg3Var);
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        th3.m56143b();
        kh3.m51806j().m53479g();
    }
}
