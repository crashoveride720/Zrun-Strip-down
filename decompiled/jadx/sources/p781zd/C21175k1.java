package p781zd;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.google.android.gms.internal.ads.yq0;
import p657ud.C19070s;

/* JADX INFO: renamed from: zd.k1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21175k1 {

    /* JADX INFO: renamed from: a */
    public final View f102834a;

    /* JADX INFO: renamed from: b */
    public Activity f102835b;

    /* JADX INFO: renamed from: c */
    public boolean f102836c;

    /* JADX INFO: renamed from: d */
    public boolean f102837d;

    /* JADX INFO: renamed from: e */
    public boolean f102838e;

    /* JADX INFO: renamed from: f */
    public final ViewTreeObserver.OnGlobalLayoutListener f102839f;

    public C21175k1(Activity activity, View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        this.f102835b = activity;
        this.f102834a = view;
        this.f102839f = onGlobalLayoutListener;
    }

    /* JADX INFO: renamed from: h */
    public static ViewTreeObserver m98886h(Activity activity) {
        View decorView;
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.getViewTreeObserver();
    }

    /* JADX INFO: renamed from: a */
    public final void m98887a(Activity activity) {
        this.f102835b = activity;
    }

    /* JADX INFO: renamed from: b */
    public final void m98888b() {
        this.f102838e = true;
        if (this.f102837d) {
            m98892f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m98889c() {
        this.f102838e = false;
        m98893g();
    }

    /* JADX INFO: renamed from: d */
    public final void m98890d() {
        this.f102837d = true;
        if (this.f102838e) {
            m98892f();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m98891e() {
        this.f102837d = false;
        m98893g();
    }

    /* JADX INFO: renamed from: f */
    public final void m98892f() {
        if (this.f102836c) {
            return;
        }
        Activity activity = this.f102835b;
        if (activity != null) {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f102839f;
            ViewTreeObserver viewTreeObserverM98886h = m98886h(activity);
            if (viewTreeObserverM98886h != null) {
                viewTreeObserverM98886h.addOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        }
        View view = this.f102834a;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = this.f102839f;
        C19070s.m92437c();
        yq0.m58332a(view, onGlobalLayoutListener2);
        this.f102836c = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m98893g() {
        Activity activity = this.f102835b;
        if (activity != null && this.f102836c) {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f102839f;
            ViewTreeObserver viewTreeObserverM98886h = m98886h(activity);
            if (viewTreeObserverM98886h != null) {
                viewTreeObserverM98886h.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.f102836c = false;
        }
    }
}
