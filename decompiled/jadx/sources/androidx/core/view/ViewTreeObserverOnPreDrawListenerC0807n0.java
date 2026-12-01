package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: androidx.core.view.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0807n0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f3796a;

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver f3797b;

    /* JADX INFO: renamed from: c */
    public final Runnable f3798c;

    public ViewTreeObserverOnPreDrawListenerC0807n0(View view, Runnable runnable) {
        this.f3796a = view;
        this.f3797b = view.getViewTreeObserver();
        this.f3798c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC0807n0 m4220a(View view, Runnable runnable) {
        if (view == null) {
            C3582i.m15514a("view == null");
            return null;
        }
        if (runnable == null) {
            C3582i.m15514a("runnable == null");
            return null;
        }
        ViewTreeObserverOnPreDrawListenerC0807n0 viewTreeObserverOnPreDrawListenerC0807n0 = new ViewTreeObserverOnPreDrawListenerC0807n0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0807n0);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0807n0);
        return viewTreeObserverOnPreDrawListenerC0807n0;
    }

    /* JADX INFO: renamed from: b */
    public void m4221b() {
        if (this.f3797b.isAlive()) {
            this.f3797b.removeOnPreDrawListener(this);
        } else {
            this.f3796a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3796a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m4221b();
        this.f3798c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3797b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m4221b();
    }
}
