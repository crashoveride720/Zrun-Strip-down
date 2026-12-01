package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ar0 extends br0 implements ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: b */
    public final WeakReference f42932b;

    public ar0(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        super(view);
        this.f42932b = new WeakReference(onScrollChangedListener);
    }

    @Override // com.google.android.gms.internal.ads.br0
    /* JADX INFO: renamed from: a */
    public final void mo46491a(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this);
    }

    @Override // com.google.android.gms.internal.ads.br0
    /* JADX INFO: renamed from: b */
    public final void mo46492b(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = (ViewTreeObserver.OnScrollChangedListener) this.f42932b.get();
        if (onScrollChangedListener != null) {
            onScrollChangedListener.onScrollChanged();
        } else {
            m47220d();
        }
    }
}
