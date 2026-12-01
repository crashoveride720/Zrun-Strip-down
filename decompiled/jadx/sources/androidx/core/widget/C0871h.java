package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: renamed from: androidx.core.widget.h */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C0871h {

    /* JADX INFO: renamed from: a */
    public OverScroller f3892a;

    public C0871h(Context context, Interpolator interpolator) {
        this.f3892a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static C0871h m4412c(Context context) {
        return m4413d(context, null);
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static C0871h m4413d(Context context, Interpolator interpolator) {
        return new C0871h(context, interpolator);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public void m4414a() {
        this.f3892a.abortAnimation();
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public boolean m4415b() {
        return this.f3892a.computeScrollOffset();
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public void m4416e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f3892a.fling(i10, i11, i12, i13, i14, i15, i16, i17);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public int m4417f() {
        return this.f3892a.getCurrY();
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public boolean m4418g() {
        return this.f3892a.isFinished();
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public void m4419h(int i10, int i11, int i12, int i13, int i14) {
        this.f3892a.startScroll(i10, i11, i12, i13, i14);
    }
}
