package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes4.dex */
public final class gg3 {

    /* JADX INFO: renamed from: a */
    public kj3 f48320a = new kj3(null);

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver.OnWindowFocusChangeListener f48321b;

    /* JADX INFO: renamed from: c */
    public View.OnAttachStateChangeListener f48322c;

    /* JADX INFO: renamed from: a */
    public final void m49712a(View view) {
        m49713b();
        if (view == null) {
            return;
        }
        this.f48320a = new kj3(view);
        eg3 eg3Var = new eg3(this);
        this.f48322c = eg3Var;
        view.addOnAttachStateChangeListener(eg3Var);
        if (view.isAttachedToWindow()) {
            m49714c(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m49713b() {
        View view = (View) this.f48320a.get();
        if (view != null) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.f48322c;
            if (onAttachStateChangeListener != null) {
                view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
                this.f48322c = null;
            }
            m49715d(view);
        }
        this.f48320a.clear();
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void m49714c(View view) {
        if (this.f48321b == null) {
            this.f48321b = new fg3(this);
            view.getViewTreeObserver().addOnWindowFocusChangeListener(this.f48321b);
            if (view.hasWindowFocus()) {
                th3.m56143b();
                kh3.m51806j().m53479g();
            }
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final void m49715d(View view) {
        if (this.f48321b != null) {
            if (view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f48321b);
            }
            this.f48321b = null;
        }
    }
}
