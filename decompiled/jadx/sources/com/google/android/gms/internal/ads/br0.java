package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class br0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f44651a;

    public br0(View view) {
        this.f44651a = new WeakReference(view);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo46491a(ViewTreeObserver viewTreeObserver);

    /* JADX INFO: renamed from: b */
    public abstract void mo46492b(ViewTreeObserver viewTreeObserver);

    /* JADX INFO: renamed from: c */
    public final void m47219c() {
        ViewTreeObserver viewTreeObserverM47221e = m47221e();
        if (viewTreeObserverM47221e != null) {
            mo46491a(viewTreeObserverM47221e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m47220d() {
        ViewTreeObserver viewTreeObserverM47221e = m47221e();
        if (viewTreeObserverM47221e != null) {
            mo46492b(viewTreeObserverM47221e);
        }
    }

    /* JADX INFO: renamed from: e */
    public final ViewTreeObserver m47221e() {
        ViewTreeObserver viewTreeObserver;
        View view = (View) this.f44651a.get();
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            return null;
        }
        return viewTreeObserver;
    }
}
